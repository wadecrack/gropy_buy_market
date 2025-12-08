package cn.bugstack.domain.activity.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * DiscountTypeEnum
 *
 * @author wadecrack
 * @since 2025-12-05 19:51
 **/
@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum DiscountTypeEnum {
    BASE(0,"基础优惠"),
    TAG(1,"人群优惠");

    private Integer code;
    private String info;

    public static DiscountTypeEnum get(Integer code){
        switch (code){
            case 0:
                return BASE;
            case 1:
                return TAG;
            default:
                throw new RuntimeException("err code!");
        }
    }
}
