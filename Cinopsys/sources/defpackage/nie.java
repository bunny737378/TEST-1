package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nie {
    public static final nie q;
    public static final nie t;
    public static final nie u;
    public static final /* synthetic */ nie[] v;

    static {
        nie nieVar = new nie("Verbose", 0);
        q = nieVar;
        nie nieVar2 = new nie("Debug", 1);
        nie nieVar3 = new nie("Info", 2);
        nie nieVar4 = new nie("Warn", 3);
        t = nieVar4;
        nie nieVar5 = new nie("Error", 4);
        u = nieVar5;
        v = new nie[]{nieVar, nieVar2, nieVar3, nieVar4, nieVar5, new nie("Assert", 5)};
    }

    public static nie valueOf(String str) {
        return (nie) Enum.valueOf(nie.class, str);
    }

    public static nie[] values() {
        return (nie[]) v.clone();
    }
}
