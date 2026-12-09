package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class gc7 {
    public static final gc7 A;
    public static final gc7 B;
    public static final gc7 C;
    public static final /* synthetic */ gc7[] D;
    public static final gc7 q;
    public static final gc7 t;
    public static final gc7 u;
    public static final gc7 v;
    public static final gc7 w;
    public static final gc7 x;
    public static final gc7 y;
    public static final gc7 z;

    static {
        gc7 gc7Var = new gc7("START_ARRAY", 0);
        q = gc7Var;
        gc7 gc7Var2 = new gc7("END_ARRAY", 1);
        t = gc7Var2;
        gc7 gc7Var3 = new gc7("START_OBJECT", 2);
        u = gc7Var3;
        gc7 gc7Var4 = new gc7("END_OBJECT", 3);
        v = gc7Var4;
        gc7 gc7Var5 = new gc7("FIELD_NAME", 4);
        w = gc7Var5;
        gc7 gc7Var6 = new gc7("VALUE_STRING", 5);
        x = gc7Var6;
        gc7 gc7Var7 = new gc7("VALUE_NUMBER_INT", 6);
        y = gc7Var7;
        gc7 gc7Var8 = new gc7("VALUE_NUMBER_FLOAT", 7);
        z = gc7Var8;
        gc7 gc7Var9 = new gc7("VALUE_TRUE", 8);
        A = gc7Var9;
        gc7 gc7Var10 = new gc7("VALUE_FALSE", 9);
        B = gc7Var10;
        gc7 gc7Var11 = new gc7("VALUE_NULL", 10);
        C = gc7Var11;
        D = new gc7[]{gc7Var, gc7Var2, gc7Var3, gc7Var4, gc7Var5, gc7Var6, gc7Var7, gc7Var8, gc7Var9, gc7Var10, gc7Var11, new gc7("NOT_AVAILABLE", 11)};
    }

    public static gc7 valueOf(String str) {
        return (gc7) Enum.valueOf(gc7.class, str);
    }

    public static gc7[] values() {
        return (gc7[]) D.clone();
    }
}
