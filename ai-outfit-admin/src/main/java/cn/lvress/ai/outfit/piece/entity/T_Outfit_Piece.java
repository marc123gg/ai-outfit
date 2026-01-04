package cn.lvress.ai.outfit.piece.entity;

import cn.lvress.ai.outfit.core.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

/**
 * @author marc
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@TableName("t_outfit_piece")
public class T_Outfit_Piece extends BaseEntity {

    private String categoryId;

    private String pieceName;

    private String tags;

    private String imagePath;
}
