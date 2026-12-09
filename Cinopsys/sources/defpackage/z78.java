package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z78 {
    public static final z78 q;
    public static final z78 t;
    public static final /* synthetic */ z78[] u;
    public static final /* synthetic */ ws4 v;

    /* JADX INFO: Fake field, exist only in values array */
    z78 EF0;

    static {
        z78 z78Var = new z78("TITLE", 0);
        z78 z78Var2 = new z78("UPDATED_AT", 1);
        q = z78Var2;
        z78 z78Var3 = new z78("CREATED_AT", 2);
        z78 z78Var4 = new z78("ITEM_COUNT", 3);
        z78 z78Var5 = new z78("WATCH_PROGRESS", 4);
        t = z78Var5;
        z78[] z78VarArr = {z78Var, z78Var2, z78Var3, z78Var4, z78Var5};
        u = z78VarArr;
        v = new ws4(z78VarArr);
    }

    public static z78 valueOf(String str) {
        return (z78) Enum.valueOf(z78.class, str);
    }

    public static z78[] values() {
        return (z78[]) u.clone();
    }
}
