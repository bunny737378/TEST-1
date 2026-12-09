package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e3b extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ q8e B;
    public final /* synthetic */ vt5 C;
    public final /* synthetic */ int D;
    public final /* synthetic */ int E;
    public q8e w;
    public ojg x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3b(q8e q8eVar, vt5 vt5Var, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = q8eVar;
        this.C = vt5Var;
        this.D = i;
        this.E = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((e3b) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new e3b(this.B, this.C, this.D, this.E, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:7:0x0011, B:18:0x0066, B:20:0x006e, B:22:0x0074, B:23:0x0076, B:26:0x0090, B:27:0x0099), top: B:34:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:7:0x0011, B:18:0x0066, B:20:0x006e, B:22:0x0074, B:23:0x0076, B:26:0x0090, B:27:0x0099), top: B:34:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0090 A[Catch: all -> 0x009a, TRY_ENTER, TryCatch #0 {all -> 0x009a, blocks: (B:7:0x0011, B:18:0x0066, B:20:0x006e, B:22:0x0074, B:23:0x0076, B:26:0x0090, B:27:0x0099), top: B:34:0x0011 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [vt5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        q8e q8eVar;
        int i;
        int i2;
        ?? r5;
        Throwable th;
        q8e q8eVar2;
        pbd pbdVar;
        List list;
        byte b = this.A;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                q8eVar = this.B;
                this.w = q8eVar;
                qt5 qt5Var = this.C;
                this.x = (ojg) qt5Var;
                i = this.D;
                this.y = i;
                i2 = this.E;
                this.z = i2;
                this.A = (byte) 1;
                r5 = qt5Var;
                if (q8eVar.a(this) != jc3Var) {
                }
                return jc3Var;
            }
            if (b != 1) {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.y;
                q8eVar2 = this.w;
                try {
                    d26.N(obj);
                    pbdVar = (pbd) obj;
                    if (pbdVar.a()) {
                        throw new u1b(pbdVar.a, pbdVar.b);
                    }
                    list = (List) pbdVar.d;
                    if (list == null) {
                        list = mp4.q;
                    }
                    iji ijiVar = new iji(new Integer(i), list, Boolean.valueOf(ayc.U(pbdVar, list.size())));
                    q8eVar2.d();
                    return ijiVar;
                } catch (Throwable th2) {
                    th = th2;
                    q8eVar2.d();
                    throw th;
                }
            }
            int i3 = this.z;
            int i4 = this.y;
            vt5 vt5Var = (vt5) this.x;
            q8e q8eVar3 = this.w;
            d26.N(obj);
            q8eVar = q8eVar3;
            i2 = i3;
            i = i4;
            r5 = vt5Var;
            Integer num = new Integer(i);
            Integer num2 = new Integer(i2);
            this.w = q8eVar;
            this.x = null;
            this.y = i;
            this.A = (byte) 2;
            Object objG = r5.g(num, num2, this);
            if (objG != jc3Var) {
                q8e q8eVar4 = q8eVar;
                obj = objG;
                q8eVar2 = q8eVar4;
                pbdVar = (pbd) obj;
                if (pbdVar.a()) {
                    throw new u1b(pbdVar.a, pbdVar.b);
                }
                list = (List) pbdVar.d;
                if (list == null) {
                    list = mp4.q;
                }
                iji ijiVar2 = new iji(new Integer(i), list, Boolean.valueOf(ayc.U(pbdVar, list.size())));
                q8eVar2.d();
                return ijiVar2;
            }
            return jc3Var;
        } catch (Throwable th3) {
            q8e q8eVar5 = q8eVar;
            th = th3;
            q8eVar2 = q8eVar5;
            q8eVar2.d();
            throw th;
        }
    }
}
