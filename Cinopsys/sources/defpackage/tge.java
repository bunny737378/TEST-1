package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class tge {
    public static final tge A;
    public static final /* synthetic */ tge[] B;
    public static final tge q;
    public static final tge t;
    public static final tge u;
    public static final tge v;
    public static final tge w;
    public static final tge x;
    public static final tge y;
    public static final tge z;

    static {
        tge tgeVar = new tge("HOME", 0);
        q = tgeVar;
        tge tgeVar2 = new tge("SYNC_BACKUP", 1);
        t = tgeVar2;
        tge tgeVar3 = new tge("APPEARANCE", 2);
        u = tgeVar3;
        tge tgeVar4 = new tge("CUSTOMIZATION", 3);
        v = tgeVar4;
        tge tgeVar5 = new tge("LANGUAGE_REGION", 4);
        w = tgeVar5;
        tge tgeVar6 = new tge("TRACKING", 5);
        x = tgeVar6;
        tge tgeVar7 = new tge("INTEGRATIONS", 6);
        y = tgeVar7;
        tge tgeVar8 = new tge("SPOILERS", 7);
        z = tgeVar8;
        tge tgeVar9 = new tge("NOTIFICATIONS", 8);
        A = tgeVar9;
        B = new tge[]{tgeVar, tgeVar2, tgeVar3, tgeVar4, tgeVar5, tgeVar6, tgeVar7, tgeVar8, tgeVar9};
    }

    public static tge valueOf(String str) {
        return (tge) Enum.valueOf(tge.class, str);
    }

    public static tge[] values() {
        return (tge[]) B.clone();
    }
}
