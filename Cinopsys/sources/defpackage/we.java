package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class we {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ we[] $VALUES;
    public static final ve Companion;
    public static final we close_workflow;
    public static final we navigate_back;
    public static final we navigate_to;
    public static final we restore_purchases;
    public static final we unknown;
    public static final we workflow;

    static {
        we weVar = new we("restore_purchases", 0);
        restore_purchases = weVar;
        we weVar2 = new we("navigate_back", 1);
        navigate_back = weVar2;
        we weVar3 = new we("navigate_to", 2);
        navigate_to = weVar3;
        we weVar4 = new we("workflow", 3);
        workflow = weVar4;
        we weVar5 = new we("close_workflow", 4);
        close_workflow = weVar5;
        we weVar6 = new we("unknown", 5);
        unknown = weVar6;
        we[] weVarArr = {weVar, weVar2, weVar3, weVar4, weVar5, weVar6};
        $VALUES = weVarArr;
        $ENTRIES = new ws4(weVarArr);
        Companion = new ve();
    }

    public static we valueOf(String str) {
        return (we) Enum.valueOf(we.class, str);
    }

    public static we[] values() {
        return (we[]) $VALUES.clone();
    }
}
