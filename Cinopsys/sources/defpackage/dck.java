package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class dck {
    public static final dck q;
    public static final dck t;
    public static final dck u;
    public static final dck v;
    public static final dck w;
    public static final dck x;
    public static final /* synthetic */ dck[] y;

    static {
        dck dckVar = new dck("ENQUEUED", 0);
        q = dckVar;
        dck dckVar2 = new dck("RUNNING", 1);
        t = dckVar2;
        dck dckVar3 = new dck("SUCCEEDED", 2);
        u = dckVar3;
        dck dckVar4 = new dck("FAILED", 3);
        v = dckVar4;
        dck dckVar5 = new dck("BLOCKED", 4);
        w = dckVar5;
        dck dckVar6 = new dck("CANCELLED", 5);
        x = dckVar6;
        y = new dck[]{dckVar, dckVar2, dckVar3, dckVar4, dckVar5, dckVar6};
    }

    public static dck valueOf(String str) {
        return (dck) Enum.valueOf(dck.class, str);
    }

    public static dck[] values() {
        return (dck[]) y.clone();
    }

    public final boolean a() {
        return this == u || this == v || this == x;
    }
}
