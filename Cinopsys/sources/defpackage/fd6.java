package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fd6 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public String y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd6(MainActivity mainActivity, cyf cyfVar, String str, m7a m7aVar, e4a e4aVar, f4b f4bVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = mainActivity;
        this.B = cyfVar;
        this.y = str;
        this.C = m7aVar;
        this.D = e4aVar;
        this.E = f4bVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((fd6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((fd6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((fd6) v((ja3) obj2, (List) obj)).x(woiVar);
            default:
                return ((fd6) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        switch (b) {
            case 0:
                fd6 fd6Var = new fd6((List) this.B, (vd6) obj2, ja3Var);
                fd6Var.D = obj;
                return fd6Var;
            case 1:
                return new fd6((MainActivity) this.A, (cyf) this.B, this.y, (m7a) this.C, (e4a) this.D, (f4b) obj2, ja3Var);
            case 2:
                fd6 fd6Var2 = new fd6((yec) obj2, ja3Var);
                fd6Var2.D = obj;
                return fd6Var2;
            default:
                return new fd6((mfk) this.C, (kp1) this.D, (String) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:234:0x062e  */
    /* JADX WARN: Code duplicated, block: B:240:0x065c A[Catch: Exception -> 0x06ab, CancellationException -> 0x06c6, TryCatch #2 {Exception -> 0x06ab, blocks: (B:238:0x0654, B:240:0x065c, B:242:0x0662, B:244:0x0666), top: B:274:0x0654 }] */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.Object[], uc2[]] */
    /* JADX WARN: Type inference failed for: r10v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:252:0x0692 -> B:253:0x0696). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:260:0x06a4 -> B:232:0x0628). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0113 -> B:47:0x0118). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r140) {
        /*
            Method dump skipped, instruction units count: 1756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd6.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd6(mfk mfkVar, kp1 kp1Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = mfkVar;
        this.D = kp1Var;
        this.E = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd6(yec yecVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = yecVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd6(List list, vd6 vd6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = list;
        this.E = vd6Var;
    }
}
