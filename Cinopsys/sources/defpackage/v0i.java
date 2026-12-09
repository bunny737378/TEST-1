package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class v0i extends ojg implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ List C;
    public final /* synthetic */ f1i D;
    public final /* synthetic */ HashSet E;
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
    public Iterator w;
    public String x;
    public n0a y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0i(List list, f1i f1iVar, HashSet hashSet, HashSet hashSet2, wci wciVar, ol9 ol9Var, q8e q8eVar, q8e q8eVar2, String str, long j, long j2, long j3, AtomicInteger atomicInteger, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = list;
        this.D = f1iVar;
        this.E = hashSet;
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
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((v0i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        v0i v0iVar = new v0i(this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, ja3Var);
        v0iVar.B = obj;
        return v0iVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:41:0x010f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d6 -> B:36:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v0i.x(java.lang.Object):java.lang.Object");
    }
}
