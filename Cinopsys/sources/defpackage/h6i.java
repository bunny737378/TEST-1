package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class h6i extends ojg implements gt5 {
    public boolean A;
    public final /* synthetic */ boolean B;
    public Object C;
    public final /* synthetic */ Object D;
    public Object E;
    public final /* synthetic */ Collection F;
    public final /* synthetic */ byte w = 0;
    public Iterator x;
    public byte y;
    public final /* synthetic */ ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6i(utj utjVar, ArrayList arrayList, boolean z, boolean z2, j1d j1dVar, Set set, ja3 ja3Var) {
        super(1, ja3Var);
        this.D = utjVar;
        this.z = arrayList;
        this.A = z;
        this.B = z2;
        this.E = j1dVar;
        this.F = set;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((h6i) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Collection collection = this.F;
        Object obj = this.D;
        switch (b) {
            case 0:
                return new h6i(this.z, (ArrayList) collection, this.B, (f7i) obj, ja3Var);
            default:
                return new h6i((utj) obj, this.z, this.A, this.B, (j1d) this.E, (Set) collection, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x0177  */
    /* JADX WARN: Code duplicated, block: B:57:0x017a  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0199  */
    /* JADX WARN: Code duplicated, block: B:61:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x017a -> B:62:0x019c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6i.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6i(ArrayList arrayList, ArrayList arrayList2, boolean z, f7i f7iVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = arrayList;
        this.F = arrayList2;
        this.B = z;
        this.D = f7iVar;
    }
}
