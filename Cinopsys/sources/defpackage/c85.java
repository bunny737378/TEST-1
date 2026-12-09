package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c85 {
    public static final c85 A;
    public static final c85 B;
    public static final c85 C;
    public static final c85 D;
    public static final c85 E;
    public static final c85 F;
    public static final /* synthetic */ c85[] G;
    public static final c85 q;
    public static final c85 t;
    public static final c85 u;
    public static final c85 v;
    public static final c85 w;
    public static final c85 x;
    public static final c85 y;
    public static final c85 z;

    static {
        c85 c85Var = new c85("NONE", 0);
        q = c85Var;
        c85 c85Var2 = new c85("SYNC_BACKUP", 1);
        t = c85Var2;
        c85 c85Var3 = new c85("SYNC_GUIDE", 2);
        u = c85Var3;
        c85 c85Var4 = new c85("COPY_ACTIVITY", 3);
        v = c85Var4;
        c85 c85Var5 = new c85("DETAILED_STATS", 4);
        w = c85Var5;
        c85 c85Var6 = new c85("APP_ICONS", 5);
        x = c85Var6;
        c85 c85Var7 = new c85("APPEARANCE", 6);
        y = c85Var7;
        c85 c85Var8 = new c85("STREAMING_SERVICES", 7);
        z = c85Var8;
        c85 c85Var9 = new c85("SPOILERS", 8);
        A = c85Var9;
        c85 c85Var10 = new c85("TRACKING_SETTINGS", 9);
        B = c85Var10;
        c85 c85Var11 = new c85("NOTIFICATIONS", 10);
        C = c85Var11;
        c85 c85Var12 = new c85("REORDER_SECTIONS", 11);
        D = c85Var12;
        c85 c85Var13 = new c85("ADD_WIDGET", 12);
        E = c85Var13;
        c85 c85Var14 = new c85("ACHIEVEMENTS", 13);
        F = c85Var14;
        G = new c85[]{c85Var, c85Var2, c85Var3, c85Var4, c85Var5, c85Var6, c85Var7, c85Var8, c85Var9, c85Var10, c85Var11, c85Var12, c85Var13, c85Var14};
    }

    public static c85 valueOf(String str) {
        return (c85) Enum.valueOf(c85.class, str);
    }

    public static c85[] values() {
        return (c85[]) G.clone();
    }
}
