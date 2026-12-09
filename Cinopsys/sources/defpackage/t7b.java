package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class t7b {
    public static final t7b q;
    public static final t7b t;
    public static final t7b u;
    public static final t7b v;
    public static final t7b w;
    public static final t7b x;
    public static final t7b y;
    public static final /* synthetic */ t7b[] z;

    static {
        t7b t7bVar = new t7b("Invalid", 0);
        q = t7bVar;
        t7b t7bVar2 = new t7b("Cancelled", 1);
        t = t7bVar2;
        t7b t7bVar3 = new t7b("InitialPending", 2);
        u = t7bVar3;
        t7b t7bVar4 = new t7b("RecomposePending", 3);
        v = t7bVar4;
        t7b t7bVar5 = new t7b("Recomposing", 4);
        w = t7bVar5;
        t7b t7bVar6 = new t7b("ApplyPending", 5);
        x = t7bVar6;
        t7b t7bVar7 = new t7b("Applied", 6);
        y = t7bVar7;
        z = new t7b[]{t7bVar, t7bVar2, t7bVar3, t7bVar4, t7bVar5, t7bVar6, t7bVar7};
    }

    public static t7b valueOf(String str) {
        return (t7b) Enum.valueOf(t7b.class, str);
    }

    public static t7b[] values() {
        return (t7b[]) z.clone();
    }
}
