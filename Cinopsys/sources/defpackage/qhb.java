package defpackage;

import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class qhb {
    public static final /* synthetic */ qhb[] A;
    public static final /* synthetic */ ws4 B;
    public static final er4 q;
    public static final Set t;
    public static final Set u;
    public static final Set v;
    public static final qhb w;
    public static final qhb x;
    public static final qhb y;
    public static final qhb z;

    static {
        qhb qhbVar = new qhb("ACTING", 0);
        w = qhbVar;
        qhb qhbVar2 = new qhb("DIRECTING", 1);
        x = qhbVar2;
        qhb qhbVar3 = new qhb("WRITING", 2);
        y = qhbVar3;
        qhb qhbVar4 = new qhb("PRODUCING", 3);
        z = qhbVar4;
        qhb[] qhbVarArr = {qhbVar, qhbVar2, qhbVar3, qhbVar4};
        A = qhbVarArr;
        B = new ws4(qhbVarArr);
        q = new er4((byte) 28);
        t = ze0.f1(new String[]{"director", "co-director", "series director"});
        u = ze0.f1(new String[]{"writer", "screenplay", "story", "teleplay", "novel", "creator", "screenstory", "author"});
        v = ze0.f1(new String[]{"producer", "executive producer", "co-producer", "associate producer", "co-executive producer", "line producer", "supervising producer", "consulting producer", "coordinating producer"});
    }

    public static qhb valueOf(String str) {
        return (qhb) Enum.valueOf(qhb.class, str);
    }

    public static qhb[] values() {
        return (qhb[]) A.clone();
    }
}
