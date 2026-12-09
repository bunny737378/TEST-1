package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a71 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a71(ip9 ip9Var, String str, wv0 wv0Var, dp9 dp9Var, String str2, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.z = ip9Var;
        this.A = str;
        this.B = wv0Var;
        this.C = dp9Var;
        this.x = str2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((a71) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.C;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new a71((g71) obj, (sc2) obj2, ja3Var);
            case 1:
                return new a71((ArrayList) obj2, this.B, obj, ja3Var, (byte) 1);
            case 2:
                return new a71((ip9) this.z, (String) obj2, (wv0) this.B, (dp9) obj, (String) this.x, ja3Var);
            case 3:
                return new a71((ArrayList) obj2, this.B, obj, ja3Var, (byte) 3);
            default:
                return new a71((v2j) obj2, (String) this.B, (tza) obj, (m1d) this.x, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:1: B:74:0x01c0->B:112:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x024d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x007c A[PHI: r11
      0x007c: PHI (r11v6 java.lang.String) = (r11v5 java.lang.String), (r11v4 java.lang.String) binds: [B:15:0x007a, B:10:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0089  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3 A[PHI: r11
      0x00b3: PHI (r11v8 java.lang.String) = (r11v7 java.lang.String), (r11v4 java.lang.String) binds: [B:25:0x00b1, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:97:0x0241  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b3, code lost:
    
        if (r5.v(r9, r23) != r6) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0221, code lost:
    
        if (r1 != r6) goto L91;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a71(g71 g71Var, sc2 sc2Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 0;
        this.C = g71Var;
        this.A = sc2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a71(v2j v2jVar, String str, tza tzaVar, m1d m1dVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 4;
        this.A = v2jVar;
        this.B = str;
        this.C = tzaVar;
        this.x = m1dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a71(ArrayList arrayList, Object obj, Object obj2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.A = arrayList;
        this.B = obj;
        this.C = obj2;
    }
}
