package com.silasadinoyi.workflow_automation.context;

public class TenantContext {
    private static final ThreadLocal<String> CURRENT_RM = new ThreadLocal<>();

    public static void setCurrentRm(String rmCode) {
        CURRENT_RM.set(rmCode);
    }

    public static String getCurrentRm() {
        return CURRENT_RM.get();
    }

    public static void clear() {
        CURRENT_RM.remove();
    }
}