package cn.lvress.ai.outfit.admin.controller;

import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.checkpoint.savers.MemorySaver;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.api.DeepSeekApi;
import org.springframework.ai.model.SimpleApiKey;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.function.BiFunction;

@RestController
public class HelloController {

    @GetMapping("/")
    public Mono<String> home() {
        // 初始化 ChatModel
        DeepSeekApi dashScopeApi = DeepSeekApi.builder()
                .apiKey(new SimpleApiKey("sk-2408dd78e58b418f82789c707e1196eb"))
                .build();

        ChatModel chatModel = DeepSeekChatModel.builder()
                .deepSeekApi(dashScopeApi)
                .build();

        // 定义天气查询工具
        ToolCallback weatherTool = FunctionToolCallback.builder("get_weather", new WeatherTool())
                .description("Get weather for a given city")
                .inputType(WeatherRequest.class)
                .build();

// 创建 agent
        ReactAgent agent = ReactAgent.builder()
                .name("weather_agent")
                .model(chatModel)
                .tools(weatherTool)
                .hooks()
                .systemPrompt("You are a helpful assistant")
                .saver(new MemorySaver())
                .build();
        return Mono.fromCallable(() -> {
                    // 在非阻塞线程池中执行可能的阻塞操作
                    AssistantMessage response = agent.call("what is the weather in San Francisco");
                    System.out.println(response.getText());
                    return "Welcome to AI Outfit with Spring WebFlux! Current weather: " + response.getText();
                })
                .doOnSubscribe(s -> System.out.println("Subscribed to Mono"))
                .subscribeOn(Schedulers.boundedElastic()); // 使用适合阻塞操作的调度器
    }
}

class WeatherRequest {
    private String city;

    public WeatherRequest() {}

    public WeatherRequest(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

class WeatherTool implements BiFunction<WeatherRequest, ToolContext, String> {
    @Override
    public String apply(WeatherRequest request, ToolContext toolContext) {
        return "It's always sunny in " + request.getCity() + "!";
    }
}