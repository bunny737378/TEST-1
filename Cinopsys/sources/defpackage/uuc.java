package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class uuc {
    public static final uuc q;
    public static final uuc t;
    public static final uuc u;
    public static final /* synthetic */ uuc[] v;

    static {
        uuc uucVar = new uuc("GENEROUS", 0);
        q = uucVar;
        uuc uucVar2 = new uuc("BALANCED", 1);
        t = uucVar2;
        uuc uucVar3 = new uuc("TOUGH", 2);
        u = uucVar3;
        v = new uuc[]{uucVar, uucVar2, uucVar3};
    }

    public static uuc valueOf(String str) {
        return (uuc) Enum.valueOf(uuc.class, str);
    }

    public static uuc[] values() {
        return (uuc[]) v.clone();
    }
}
