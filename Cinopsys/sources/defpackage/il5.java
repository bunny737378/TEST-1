package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class il5 {
    public static final il5 q;
    public static final /* synthetic */ il5[] t;
    public static final /* synthetic */ ws4 u;

    static {
        il5 il5Var = new il5("INCOMING", 0);
        q = il5Var;
        il5[] il5VarArr = {il5Var, new il5("PENDING", 1)};
        t = il5VarArr;
        u = new ws4(il5VarArr);
    }

    public static il5 valueOf(String str) {
        return (il5) Enum.valueOf(il5.class, str);
    }

    public static il5[] values() {
        return (il5[]) t.clone();
    }
}
