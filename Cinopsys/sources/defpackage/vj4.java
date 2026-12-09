package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vj4 {
    public static final vj4 q;
    public static final vj4 t;
    public static final vj4 u;
    public static final vj4 v;
    public static final vj4 w;
    public static final vj4 x;
    public static final /* synthetic */ vj4[] y;

    static {
        vj4 vj4Var = new vj4("Loading", 0);
        q = vj4Var;
        vj4 vj4Var2 = new vj4("Ready", 1);
        t = vj4Var2;
        vj4 vj4Var3 = new vj4("Empty", 2);
        u = vj4Var3;
        vj4 vj4Var4 = new vj4("NotConnected", 3);
        v = vj4Var4;
        vj4 vj4Var5 = new vj4("NeedsConsent", 4);
        w = vj4Var5;
        vj4 vj4Var6 = new vj4("Error", 5);
        x = vj4Var6;
        y = new vj4[]{vj4Var, vj4Var2, vj4Var3, vj4Var4, vj4Var5, vj4Var6};
    }

    public static vj4 valueOf(String str) {
        return (vj4) Enum.valueOf(vj4.class, str);
    }

    public static vj4[] values() {
        return (vj4[]) y.clone();
    }
}
