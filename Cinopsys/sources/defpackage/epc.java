package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class epc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ epc(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    private final Object A(Object obj) {
        Object value;
        Object value2;
        bze bzeVar = (bze) this.y;
        n5g n5gVar = bzeVar.W;
        byte b = this.x;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (b != 0) {
                if (b == 1) {
                    d26.N(obj);
                } else {
                    if (b != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
            }
            d26.N(obj);
            w6j w6jVar = bzeVar.l;
            String str = bzeVar.F;
            String str2 = (String) this.z;
            this.x = (byte) 1;
            Object objQ = w6jVar.Q(this, null, str, str2, "WatchedStatusRepository.rewatchAllShowEpisodes");
            if (objQ != jc3Var) {
                objQ = woiVar;
            }
            if (objQ != jc3Var) {
            }
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -294913, 67108863)));
            fy6 fy6Var = bzeVar.z;
            this.x = (byte) 2;
            return fy6Var.b(this) == jc3Var ? jc3Var : woiVar;
        } catch (Exception e) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, e.getMessage(), false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -819201, 67108863)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0167, code lost:
    
        if (r1 == r11) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r133) {
        /*
            Method dump skipped, instruction units count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.epc.z(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((epc) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
            case 12:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((epc) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new epc((byte) 0, ja3Var, (gpc) this.y, (fpc) obj2);
            case 1:
                return new epc((byte) 1, ja3Var, (xld) this.y, (et5) obj2);
            case 2:
                return new epc((byte) 2, ja3Var, (wzd) this.y, (noi) obj2);
            case 3:
                return new epc((byte) 3, ja3Var, (kie) this.y, (pfe) obj2);
            case 4:
                return new epc((byte) 4, ja3Var, (kie) this.y, (String) obj2);
            case 5:
                return new epc((byte) 5, ja3Var, (kie) this.y, (Uri) obj2);
            case 6:
                return new epc((bze) obj2, ja3Var, (byte) 6);
            case 7:
                return new epc((bze) obj2, ja3Var, (byte) 7);
            case 8:
                return new epc((byte) 8, ja3Var, (bze) this.y, (String) obj2);
            case 9:
                return new epc((byte) 9, ja3Var, (rg5) this.y, (e4a) obj2);
            case 10:
                return new epc((byte) 10, ja3Var, (p3g) this.y, (u3g) obj2);
            case 11:
                return new epc((r92) obj2, ja3Var, (byte) 11);
            case 12:
                return new epc((byte) 12, ja3Var, (p4g) this.y, (mqb) obj2);
            default:
                return new epc((byte) 13, ja3Var, (bch) this.y, (ybh) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x025c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0266  */
    /* JADX WARN: Code duplicated, block: B:137:0x0274  */
    /* JADX WARN: Code duplicated, block: B:143:0x027d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0287  */
    /* JADX WARN: Code duplicated, block: B:146:0x028f  */
    /* JADX WARN: Code duplicated, block: B:311:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0216, code lost:
    
        if (r0 == r10) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x041c, code lost:
    
        if (defpackage.bf3.p(2000, r137) == r10) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0664, code lost:
    
        if (defpackage.bf3.p(2000, r137) == r10) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x07a4, code lost:
    
        if (r0 == r10) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x08fb, code lost:
    
        if (r0 != r10) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x090a, code lost:
    
        if (r0 == r10) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x09b2, code lost:
    
        if (r0 != r10) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x09c1, code lost:
    
        if (r0 != r10) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x09db, code lost:
    
        if (r0 == r10) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0127, code lost:
    
        if (r2.c(r3, r137) != r10) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017d, code lost:
    
        if (r2.e(r3, r137) == r10) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r138) {
        /*
            Method dump skipped, instruction units count: 2576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.epc.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ epc(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }
}
