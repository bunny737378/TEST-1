package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a3j {
    public static final a3j q;
    public static final a3j t;
    public static final a3j u;
    public static final a3j v;
    public static final a3j w;
    public static final a3j x;
    public static final /* synthetic */ a3j[] y;

    static {
        a3j a3jVar = new a3j("STREAM", 0);
        q = a3jVar;
        a3j a3jVar2 = new a3j("FREE", 1);
        t = a3jVar2;
        a3j a3jVar3 = new a3j("ADS", 2);
        u = a3jVar3;
        a3j a3jVar4 = new a3j("RENT", 3);
        v = a3jVar4;
        a3j a3jVar5 = new a3j("BUY", 4);
        w = a3jVar5;
        a3j a3jVar6 = new a3j("RENT_BUY", 5);
        x = a3jVar6;
        y = new a3j[]{a3jVar, a3jVar2, a3jVar3, a3jVar4, a3jVar5, a3jVar6};
    }

    public static a3j valueOf(String str) {
        return (a3j) Enum.valueOf(a3j.class, str);
    }

    public static a3j[] values() {
        return (a3j[]) y.clone();
    }
}
