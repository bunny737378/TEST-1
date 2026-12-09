package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class p2d {
    public static final p2d q;
    public static final p2d t;
    public static final p2d u;
    public static final p2d v;
    public static final p2d w;
    public static final p2d x;
    public static final p2d y;
    public static final /* synthetic */ p2d[] z;

    static {
        p2d p2dVar = new p2d("SECONDS", 0);
        q = p2dVar;
        p2d p2dVar2 = new p2d("MINUTES", 1);
        t = p2dVar2;
        p2d p2dVar3 = new p2d("HOURS", 2);
        u = p2dVar3;
        p2d p2dVar4 = new p2d("DAYS", 3);
        v = p2dVar4;
        p2d p2dVar5 = new p2d("WEEKS", 4);
        w = p2dVar5;
        p2d p2dVar6 = new p2d("MONTHS", 5);
        x = p2dVar6;
        p2d p2dVar7 = new p2d("YEARS", 6);
        y = p2dVar7;
        z = new p2d[]{p2dVar, p2dVar2, p2dVar3, p2dVar4, p2dVar5, p2dVar6, p2dVar7};
    }

    public static p2d valueOf(String str) {
        return (p2d) Enum.valueOf(p2d.class, str);
    }

    public static p2d[] values() {
        return (p2d[]) z.clone();
    }
}
