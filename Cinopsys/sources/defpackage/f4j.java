package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f4j {
    public static final f4j q;
    public static final f4j t;
    public static final /* synthetic */ f4j[] u;

    static {
        f4j f4jVar = new f4j("RESTAMP_ALL", 0);
        q = f4jVar;
        f4j f4jVar2 = new f4j("PRESERVE_EXISTING", 1);
        t = f4jVar2;
        u = new f4j[]{f4jVar, f4jVar2};
    }

    public static f4j valueOf(String str) {
        return (f4j) Enum.valueOf(f4j.class, str);
    }

    public static f4j[] values() {
        return (f4j[]) u.clone();
    }
}
