package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class d1i extends ojg implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ List C;
    public final /* synthetic */ HashSet D;
    public final /* synthetic */ f1i E;
    public final /* synthetic */ HashSet F;
    public final /* synthetic */ wci G;
    public final /* synthetic */ ol9 H;
    public final /* synthetic */ q8e I;
    public final /* synthetic */ q8e J;
    public final /* synthetic */ String K;
    public final /* synthetic */ long L;
    public final /* synthetic */ long M;
    public final /* synthetic */ long N;
    public final /* synthetic */ AtomicInteger O;
    public final /* synthetic */ AtomicBoolean P;
    public Iterator w;
    public String x;
    public cze y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1i(List list, HashSet hashSet, f1i f1iVar, HashSet hashSet2, wci wciVar, ol9 ol9Var, q8e q8eVar, q8e q8eVar2, String str, long j, long j2, long j3, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = list;
        this.D = hashSet;
        this.E = f1iVar;
        this.F = hashSet2;
        this.G = wciVar;
        this.H = ol9Var;
        this.I = q8eVar;
        this.J = q8eVar2;
        this.K = str;
        this.L = j;
        this.M = j2;
        this.N = j3;
        this.O = atomicInteger;
        this.P = atomicBoolean;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((d1i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        d1i d1iVar = new d1i(this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, ja3Var);
        d1iVar.B = obj;
        return d1iVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00dc -> B:36:0x00de). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1i.x(java.lang.Object):java.lang.Object");
    }
}
