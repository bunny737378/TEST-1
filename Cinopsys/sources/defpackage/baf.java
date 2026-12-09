package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class baf extends ojg implements gt5 {
    public long A;
    public byte B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ daf D;
    public final /* synthetic */ ArrayList E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ long H;
    public daf w;
    public ArrayList x;
    public Iterator y;
    public wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public baf(boolean z, daf dafVar, ArrayList arrayList, boolean z2, boolean z3, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.C = z;
        this.D = dafVar;
        this.E = arrayList;
        this.F = z2;
        this.G = z3;
        this.H = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((baf) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new baf(this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00fe -> B:37:0x0103). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.baf.x(java.lang.Object):java.lang.Object");
    }
}
