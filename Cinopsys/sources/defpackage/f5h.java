package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f5h {
    public static final f5h q;
    public static final f5h t;
    public static final f5h u;
    public static final /* synthetic */ f5h[] v;
    public static final /* synthetic */ ws4 w;

    static {
        f5h f5hVar = new f5h("REVIEW", 0);
        q = f5hVar;
        f5h f5hVar2 = new f5h("DESCRIPTION", 1);
        t = f5hVar2;
        f5h f5hVar3 = new f5h("NONE", 2);
        u = f5hVar3;
        f5h[] f5hVarArr = {f5hVar, f5hVar2, f5hVar3};
        v = f5hVarArr;
        w = new ws4(f5hVarArr);
    }

    public static f5h valueOf(String str) {
        return (f5h) Enum.valueOf(f5h.class, str);
    }

    public static f5h[] values() {
        return (f5h[]) v.clone();
    }
}
