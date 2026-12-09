package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class sb2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb2(mp3 mp3Var, xk9 xk9Var, mfc mfcVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = mp3Var;
        this.z = xk9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((sb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((sb2) v((ja3) obj2, (sg5) obj)).x(woiVar);
            default:
                return ((sb2) v((ja3) obj2, (sfi) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new sb2((byte) 0, ja3Var, this.y, obj2);
            case 1:
                return new sb2((mp3) this.y, (xk9) obj2, (mfc) null, ja3Var);
            case 2:
                return new sb2((byte) 2, ja3Var, this.y, obj2);
            case 3:
                return new sb2((byte) 3, ja3Var, this.y, obj2);
            case 4:
                return new sb2((byte) 4, ja3Var, this.y, obj2);
            case 5:
                return new sb2((byte) 5, ja3Var, this.y, obj2);
            case 6:
                return new sb2((gy0) obj2, ja3Var, (byte) 6);
            case 7:
                sb2 sb2Var = new sb2((Context) obj2, ja3Var, (byte) 7);
                sb2Var.y = obj;
                return sb2Var;
            default:
                sb2 sb2Var2 = new sb2((dji) obj2, ja3Var, (byte) 8);
                sb2Var2.y = obj;
                return sb2Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0161 A[PHI: r0 r2
      0x0161: PHI (r0v64 vt) = (r0v70 vt), (r0v76 vt) binds: [B:58:0x015f, B:54:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r2v18 java.lang.Object) = (r2v21 java.lang.Object), (r2v22 java.lang.Object) binds: [B:58:0x015f, B:54:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02cc, code lost:
    
        if (r3.b(r18) == r8) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0352, code lost:
    
        if (r0 == r8) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x039f, code lost:
    
        if (r0 == r8) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03a4, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x03ea, code lost:
    
        if (r0.s(r18) == r8) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0169, code lost:
    
        if (r0.p(r2, r18) == r8) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01af, code lost:
    
        if (r0.c(r18, r7) == r8) goto L84;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0169 -> B:62:0x016d). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb2(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb2(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }
}
