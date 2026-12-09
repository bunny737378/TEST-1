package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class g9j {
    public static final g9j q;
    public static final g9j t;
    public static final /* synthetic */ g9j[] u;

    static {
        g9j g9jVar = new g9j("Start", 0);
        q = g9jVar;
        g9j g9jVar2 = new g9j("End", 1);
        t = g9jVar2;
        u = new g9j[]{g9jVar, g9jVar2};
    }

    public static g9j valueOf(String str) {
        return (g9j) Enum.valueOf(g9j.class, str);
    }

    public static g9j[] values() {
        return (g9j[]) u.clone();
    }
}
