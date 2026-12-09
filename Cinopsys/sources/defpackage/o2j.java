package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o2j extends ojg implements ut5 {
    public Set A;
    public Set B;
    public pbd C;
    public b3b D;
    public List E;
    public List F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public byte X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ v2j Z;
    public final /* synthetic */ xy6 a0;
    public wv0 w;
    public ff6 x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2j(v2j v2jVar, xy6 xy6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.Z = v2jVar;
        this.a0 = xy6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((o2j) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        o2j o2jVar = new o2j(this.Z, this.a0, ja3Var);
        o2jVar.Y = obj;
        return o2jVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x0b1c -> B:138:0x0809). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:286:0x0f70 -> B:287:0x0f94). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 50681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r51) {
        /*
            Method dump skipped, instruction units count: 5068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2j.x(java.lang.Object):java.lang.Object");
    }
}
