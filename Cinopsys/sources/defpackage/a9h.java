package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a9h {
    public static final a9h q;
    public static final a9h t;
    public static final a9h u;
    public static final a9h v;
    public static final a9h w;
    public static final a9h x;
    public static final /* synthetic */ a9h[] y;

    static {
        a9h a9hVar = new a9h("SYNCING", 0);
        q = a9hVar;
        a9h a9hVar2 = new a9h("DEVICE_ONLY", 1);
        t = a9hVar2;
        a9h a9hVar3 = new a9h("NOT_SYNCING", 2);
        u = a9hVar3;
        a9h a9hVar4 = new a9h("NOT_CONNECTED", 3);
        v = a9hVar4;
        a9h a9hVar5 = new a9h("EXPIRED", 4);
        w = a9hVar5;
        a9h a9hVar6 = new a9h("NEEDS_REVIEW", 5);
        x = a9hVar6;
        y = new a9h[]{a9hVar, a9hVar2, a9hVar3, a9hVar4, a9hVar5, a9hVar6};
    }

    public static a9h valueOf(String str) {
        return (a9h) Enum.valueOf(a9h.class, str);
    }

    public static a9h[] values() {
        return (a9h[]) y.clone();
    }
}
