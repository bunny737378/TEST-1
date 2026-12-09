package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class kf0 {
    public static final kf0 q;
    public static final kf0 t;
    public static final /* synthetic */ kf0[] u;
    public static final /* synthetic */ ws4 v;

    static {
        kf0 kf0Var = new kf0("POSTER", 0);
        q = kf0Var;
        kf0 kf0Var2 = new kf0("BACKDROP", 1);
        kf0 kf0Var3 = new kf0("LOGO", 2);
        t = kf0Var3;
        kf0[] kf0VarArr = {kf0Var, kf0Var2, kf0Var3};
        u = kf0VarArr;
        v = new ws4(kf0VarArr);
    }

    public static kf0 valueOf(String str) {
        return (kf0) Enum.valueOf(kf0.class, str);
    }

    public static kf0[] values() {
        return (kf0[]) u.clone();
    }
}
