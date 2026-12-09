package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class fw8 extends ojg implements gt5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ ArrayList B;
    public final /* synthetic */ ArrayList C;
    public final /* synthetic */ ArrayList D;
    public final /* synthetic */ String E;
    public w58 F;
    public final /* synthetic */ w58 G;
    public final /* synthetic */ byte w;
    public Object x;
    public Iterator y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw8(boolean z, ArrayList arrayList, ArrayList arrayList2, w58 w58Var, ArrayList arrayList3, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.A = z;
        this.B = arrayList;
        this.C = arrayList2;
        this.G = w58Var;
        this.D = arrayList3;
        this.E = str;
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
        return ((fw8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        w58 w58Var = this.G;
        switch (b) {
            case 0:
                return new fw8(this.A, this.B, this.C, (gw8) w58Var, this.D, this.E, ja3Var, (byte) 0);
            default:
                return new fw8(this.A, this.B, this.C, (qef) w58Var, this.D, this.E, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:0: B:33:0x00e2->B:79:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:3: B:70:0x01c6->B:88:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d0, code lost:
    
        if (r1.g(r6, r17) != r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01b4, code lost:
    
        if (r1.g(r6, r17) != r10) goto L67;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw8.x(java.lang.Object):java.lang.Object");
    }
}
