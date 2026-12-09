package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b9h {
    public static final b9h q;
    public static final b9h t;
    public static final b9h u;
    public static final b9h v;
    public static final b9h w;
    public static final /* synthetic */ b9h[] x;

    static {
        b9h b9hVar = new b9h("REVIEW", 0);
        q = b9hVar;
        b9h b9hVar2 = new b9h("SIGN_IN_SHEET", 1);
        t = b9hVar2;
        b9h b9hVar3 = new b9h("SWITCH", 2);
        u = b9hVar3;
        b9h b9hVar4 = new b9h("SYNC_BUSY", 3);
        v = b9hVar4;
        b9h b9hVar5 = new b9h("NONE", 4);
        w = b9hVar5;
        x = new b9h[]{b9hVar, b9hVar2, b9hVar3, b9hVar4, b9hVar5};
    }

    public static b9h valueOf(String str) {
        return (b9h) Enum.valueOf(b9h.class, str);
    }

    public static b9h[] values() {
        return (b9h[]) x.clone();
    }
}
