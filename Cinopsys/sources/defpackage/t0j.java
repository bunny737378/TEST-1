package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class t0j {
    public static final t0j q;
    public static final /* synthetic */ t0j[] t;

    static {
        t0j t0jVar = new t0j("Visible", 0);
        q = t0jVar;
        t = new t0j[]{t0jVar, new t0j("Invisible", 1), new t0j("Gone", 2)};
    }

    public static t0j valueOf(String str) {
        return (t0j) Enum.valueOf(t0j.class, str);
    }

    public static t0j[] values() {
        return (t0j[]) t.clone();
    }
}
