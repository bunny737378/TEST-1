package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class xs9 {
    public static final xs9 q;
    public static final xs9 t;
    public static final /* synthetic */ xs9[] u;
    public static final /* synthetic */ ws4 v;

    static {
        xs9 xs9Var = new xs9("PLAYS", 0);
        q = xs9Var;
        xs9 xs9Var2 = new xs9("WATCH_TIME", 1);
        t = xs9Var2;
        xs9[] xs9VarArr = {xs9Var, xs9Var2};
        u = xs9VarArr;
        v = new ws4(xs9VarArr);
    }

    public static xs9 valueOf(String str) {
        return (xs9) Enum.valueOf(xs9.class, str);
    }

    public static xs9[] values() {
        return (xs9[]) u.clone();
    }
}
