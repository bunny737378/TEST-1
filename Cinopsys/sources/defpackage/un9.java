package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class un9 {
    public static final un9 q;
    public static final un9 t;
    public static final un9 u;
    public static final un9 v;
    public static final un9 w;
    public static final /* synthetic */ un9[] x;
    public static final /* synthetic */ ws4 y;

    static {
        un9 un9Var = new un9("ALREADY_THERE", 0);
        q = un9Var;
        un9 un9Var2 = new un9("NOT_SUPPORTED", 1);
        t = un9Var2;
        un9 un9Var3 = new un9("NOT_FOUND", 2);
        u = un9Var3;
        un9 un9Var4 = new un9("UNREACHABLE", 3);
        v = un9Var4;
        un9 un9Var5 = new un9("PROTECTED", 4);
        w = un9Var5;
        un9[] un9VarArr = {un9Var, un9Var2, un9Var3, un9Var4, un9Var5};
        x = un9VarArr;
        y = new ws4(un9VarArr);
    }

    public static un9 valueOf(String str) {
        return (un9) Enum.valueOf(un9.class, str);
    }

    public static un9[] values() {
        return (un9[]) x.clone();
    }
}
