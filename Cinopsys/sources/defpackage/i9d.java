package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class i9d {
    public static final i9d q;
    public static final i9d t;
    public static final /* synthetic */ i9d[] u;

    static {
        i9d i9dVar = new i9d("Restart", 0);
        q = i9dVar;
        i9d i9dVar2 = new i9d("Reverse", 1);
        t = i9dVar2;
        u = new i9d[]{i9dVar, i9dVar2};
    }

    public static i9d valueOf(String str) {
        return (i9d) Enum.valueOf(i9d.class, str);
    }

    public static i9d[] values() {
        return (i9d[]) u.clone();
    }
}
