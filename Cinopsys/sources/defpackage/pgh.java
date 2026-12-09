package defpackage;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class pgh extends ojg implements ut5 {
    public final /* synthetic */ List A;
    public Object B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public Object H;
    public final /* synthetic */ Serializable I;
    public final /* synthetic */ Object J;
    public final /* synthetic */ Object K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ byte w = 1;
    public List x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgh(q8e q8eVar, w68 w68Var, qgh qghVar, AtomicInteger atomicInteger, ut5 ut5Var, AtomicInteger atomicInteger2, List list, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = q8eVar;
        this.J = w68Var;
        this.K = qghVar;
        this.H = atomicInteger;
        this.L = ut5Var;
        this.I = atomicInteger2;
        this.A = list;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((pgh) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((pgh) v((ja3) obj2, (List) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.L;
        Object obj3 = this.K;
        Object obj4 = this.J;
        Serializable serializable = this.I;
        switch (b) {
            case 0:
                return new pgh((q8e) this.C, (w68) obj4, (qgh) obj3, (AtomicInteger) this.H, (ut5) obj2, (AtomicInteger) serializable, this.A, ja3Var);
            default:
                pgh pghVar = new pgh((m1d) serializable, (LinkedHashSet) obj4, (Set) obj3, (f7i) obj2, this.A, ja3Var);
                pghVar.z = obj;
                return pghVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x009d  */
    /* JADX WARN: Code duplicated, block: B:16:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:18:0x0129  */
    /* JADX WARN: Code duplicated, block: B:21:0x0145  */
    /* JADX WARN: Code duplicated, block: B:22:0x014e  */
    /* JADX WARN: Code duplicated, block: B:26:0x017b  */
    /* JADX WARN: Code duplicated, block: B:28:0x01af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x017b -> B:27:0x0185). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01af -> B:29:0x01b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pgh.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgh(m1d m1dVar, LinkedHashSet linkedHashSet, Set set, f7i f7iVar, List list, ja3 ja3Var) {
        super(2, ja3Var);
        this.I = m1dVar;
        this.J = linkedHashSet;
        this.K = set;
        this.L = f7iVar;
        this.A = list;
    }
}
