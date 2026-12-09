package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f3h {
    public static final f3h q;
    public static final f3h t;
    public static final f3h u;
    public static final /* synthetic */ f3h[] v;

    static {
        f3h f3hVar = new f3h("None", 0);
        q = f3hVar;
        f3h f3hVar2 = new f3h("Touch", 1);
        t = f3hVar2;
        f3h f3hVar3 = new f3h("Mouse", 2);
        u = f3hVar3;
        v = new f3h[]{f3hVar, f3hVar2, f3hVar3};
    }

    public static f3h valueOf(String str) {
        return (f3h) Enum.valueOf(f3h.class, str);
    }

    public static f3h[] values() {
        return (f3h[]) v.clone();
    }
}
