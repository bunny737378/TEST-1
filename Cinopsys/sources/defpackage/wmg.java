package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wmg {
    public static final wmg q;
    public static final wmg t;
    public static final wmg u;
    public static final /* synthetic */ wmg[] v;

    static {
        wmg wmgVar = new wmg("SUCCESS", 0);
        q = wmgVar;
        wmg wmgVar2 = new wmg("RETRY", 1);
        t = wmgVar2;
        wmg wmgVar3 = new wmg("FAILURE", 2);
        u = wmgVar3;
        v = new wmg[]{wmgVar, wmgVar2, wmgVar3};
    }

    public static wmg valueOf(String str) {
        return (wmg) Enum.valueOf(wmg.class, str);
    }

    public static wmg[] values() {
        return (wmg[]) v.clone();
    }
}
