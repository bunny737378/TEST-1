package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class hdh {
    public static final hdh q;
    public static final hdh t;
    public static final hdh u;
    public static final hdh v;
    public static final hdh w;
    public static final hdh x;
    public static final /* synthetic */ hdh[] y;
    public static final /* synthetic */ ws4 z;

    static {
        hdh hdhVar = new hdh("CLASSIC", 0);
        q = hdhVar;
        hdh hdhVar2 = new hdh("POSTER", 1);
        t = hdhVar2;
        hdh hdhVar3 = new hdh("CINEMA", 2);
        u = hdhVar3;
        hdh hdhVar4 = new hdh("TICKET", 3);
        v = hdhVar4;
        hdh hdhVar5 = new hdh("QUOTE", 4);
        w = hdhVar5;
        hdh hdhVar6 = new hdh("LOGO", 5);
        x = hdhVar6;
        hdh[] hdhVarArr = {hdhVar, hdhVar2, hdhVar3, hdhVar4, hdhVar5, hdhVar6};
        y = hdhVarArr;
        z = new ws4(hdhVarArr);
    }

    public static hdh valueOf(String str) {
        return (hdh) Enum.valueOf(hdh.class, str);
    }

    public static hdh[] values() {
        return (hdh[]) y.clone();
    }
}
