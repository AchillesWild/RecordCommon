package com.achilles.record.enums;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum ModelEnum {

    MISSION("mission", "待办", 0),
    MISSION_CALENDAR("mission_calendar","待办-日历", 0),

    NOTE("note", "笔记", 1),
    NOTE_CALENDAR("note_calendar","笔记-日历", 1),

    NOTES("notes", "日记", 1),
    NOTES_CALENDAR("notes_calendar","日记-日历", 1),

    FINANCE("finance", "账务-明细", 2),
    FINANCE_CALENDAR("finance_calendar","账务-日历", 3),
    FINANCE_DATE("finance_date","账务-天", 3),
    FINANCE_WEEK("finance_week","账务-周", 3),
    FINANCE_MONTH("finance_month","账务-月", 3),
    FINANCE_MONTH_CALENDAR("finance_month_calendar","账务-月历", 3),
    FINANCE_SEASON("finance_season","账务-季", 4),
    FINANCE_YEAR("finance_year","账务-年", 4),
    FINANCE_TRANSACTION_TYPE("finance_transaction_type","收/支类型", 4),
    FINANCE_COMMON("finance_common","账务-公用", 4),
    FINANCE_TRANSFER("finance_transfer","账务-转账明细", 4),
    FINANCE_REIMBURSE_TRANSACTION("finance_reimburse_transaction","账务-报销类型", 4),
    FINANCE_REIMBURSE("finance_reimburse","账务-报销明细", 4),

    FINANCE_TO_INCOME("finance_to_income","账务-待收明细", 4),
    FINANCE_TO_PAY("finance_to_pay","账务-待付明细", 4),


    PRODUCT_OUTPUT("product_output", "计量-明细", 5),
    PRODUCT_OUTPUT_CALENDAR("product_output_calendar","计量-日历", 6),
    PRODUCT_OUTPUT_DATE("product_output_date", "计量-日", 6),
    PRODUCT_OUTPUT_WEEK("product_output_week", "计量-周", 6),
    PRODUCT_OUTPUT_MONTH("product_output_month", "计量-月度", 6),
    PRODUCT_OUTPUT_MONTH_CALENDAR("product_output_month_calendar","计量-月历", 6),
    PRODUCT_OUTPUT_YEAR("product_output_year", "计量-年度", 6),
    PRODUCT("product", "计量物", 7),

    GOODS_TRADE("goods_trade", "买/卖-明细", 8),
    GOODS_TRADE_CALENDAR("goods_trade_calendar","买/卖-日历", 9),
    GOODS_TRADE_MONTH("goods_trade_month", "买/卖-月度", 9),
    GOODS_TRADE_YEAR("goods_trade_year", "买/卖-年度", 9),
    SUPPLIER("supplier", "供应商", 10),
    GOODS( "goods", "商品", 11),

    SHARE_AREA("share_area", "公告栏", 12),

    SHARE_USER("share_user", "分享用户", 13),

    USER("user", "用户", 14),

    USER_NOTICE("user_notice", "用户通知", 15),

    CONFIG("config", "配置", 16),

    COMMON("common", "公共", 17),
    ;

    private String key;

    private String value;

    private Integer sort;

    ModelEnum(String key, String value, Integer sort) {
        this.key = key;
        this.value = value;
        this.sort = sort;
    }

    public String getValue() {
        return value;
    }

    public String getKey() {
        return key;
    }

    public Integer getSort() {
        return sort;
    }

    public static String getValue(String key) {
        return keyValueMap.get(key);
    }

    public static Map<String, String> keyValueMap = new HashMap<>();
    public static Map<String, Integer> keySortMap = new HashMap<>();

    static {
        for (ModelEnum modelEnum : EnumSet.allOf(ModelEnum.class)) {
            keyValueMap.put(modelEnum.getKey(), modelEnum.getValue());
            keySortMap.put(modelEnum.getKey(), modelEnum.getSort());
        }
    }

    public static boolean contains(String key){

        if(key == null || "".equals(key)){
            return false;
        }

        String value = keyValueMap.get(key);
        if(value != null) {
            return true;
        }

        return false;
    }

}
