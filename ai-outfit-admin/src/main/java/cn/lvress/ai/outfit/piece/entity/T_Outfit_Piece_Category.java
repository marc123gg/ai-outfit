package cn.lvress.ai.outfit.piece.entity;


import cn.lvress.ai.outfit.core.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@TableName("t_outfit_piece_category")
public class T_Outfit_Piece_Category extends BaseEntity {

    private String categoryName;
}
