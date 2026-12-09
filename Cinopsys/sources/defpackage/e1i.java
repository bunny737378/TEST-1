package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class e1i extends ojg implements ut5 {
    public long A;
    public long B;
    public boolean C;
    public HashSet D;
    public HashSet E;
    public String F;
    public List G;
    public ol9 H;
    public AtomicInteger I;
    public AtomicBoolean J;
    public q8e K;
    public q8e L;
    public f1i M;
    public wci N;
    public Iterator O;
    public List P;
    public int Q;
    public int R;
    public byte S;
    public final /* synthetic */ f1i T;
    public final /* synthetic */ wci U;
    public long w;
    public long x;
    public long y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1i(f1i f1iVar, wci wciVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.T = f1iVar;
        this.U = wciVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((e1i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new e1i(this.T, this.U, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x0437  */
    /* JADX WARN: Code duplicated, block: B:45:0x04d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x04d6 -> B:46:0x04f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r56) {
        /*
            Method dump skipped, instruction units count: 1770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1i.x(java.lang.Object):java.lang.Object");
    }
}
