package defpackage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class br4 implements b67 {
    public final bzc a;
    public final vx b;
    public final pe8 c;
    public final p26 d;

    public br4(bzc bzcVar, vx vxVar, pe8 pe8Var) {
        this.a = bzcVar;
        this.b = vxVar;
        this.c = pe8Var;
        this.d = new p26(bzcVar, pe8Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // defpackage.b67
    public final Object a(ezc ezcVar, ja3 ja3Var) throws Throwable {
        ar4 ar4Var;
        ezc ezcVar2 = ezcVar;
        p26 p26Var = this.d;
        if (ja3Var instanceof ar4) {
            ar4Var = (ar4) ja3Var;
            int i = ar4Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ar4Var.y = i - Integer.MIN_VALUE;
            } else {
                ar4Var = new ar4(this, (la3) ja3Var);
            }
        } else {
            ar4Var = new ar4(this, (la3) ja3Var);
        }
        ar4 ar4Var2 = ar4Var;
        Object obj = ar4Var2.w;
        int i2 = ar4Var2.y;
        if (i2 == 0) {
            d26.N(obj);
            try {
                kv6 kv6Var = (kv6) ezcVar2.e;
                Object obj2 = kv6Var.b;
                wsf wsfVar = (wsf) ezcVar2.f;
                pp6 pp6Var = (pp6) ezcVar2.g;
                yra yraVarC = this.c.C(kv6Var, wsfVar);
                vnd vndVar = yraVarC.c;
                List list = this.a.d.b;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    k3b k3bVar = (k3b) list.get(i3);
                    az azVar = (az) k3bVar.q;
                    if (((kg2) k3bVar.t).e(obj2)) {
                        azVar.getClass();
                        ksi ksiVarA = azVar.a(obj2, yraVarC);
                        if (ksiVarA != null) {
                            obj2 = ksiVarA;
                        }
                    }
                }
                hj9 hj9VarS = p26Var.s(kv6Var, obj2, yraVarC, pp6Var);
                ij9 ij9VarL = hj9VarS != null ? p26Var.l(kv6Var, hj9VarS, wsfVar, vndVar) : null;
                if (ij9VarL == null) {
                    yb3 yb3Var = kv6Var.g;
                    yq4 yq4Var = new yq4(this, kv6Var, obj2, yraVarC, pp6Var, hj9VarS, ezcVar2, (ja3) null);
                    ar4Var2.v = ezcVar2;
                    ar4Var2.y = 1;
                    Object objT = i53.T(yb3Var, yq4Var, ar4Var2);
                    jc3 jc3Var = jc3.q;
                    return objT == jc3Var ? jc3Var : objT;
                }
                Map map = ij9VarL.b;
                qt6 qt6Var = ij9VarL.a;
                bo3 bo3Var = bo3.q;
                Object obj3 = map.get("coil#disk_cache_key");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get("coil#is_sampled");
                Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                return new lfg(qt6Var, kv6Var, bo3Var, hj9VarS, str, bool != null ? bool.booleanValue() : false, ezcVar2.a);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ezc ezcVar3 = ar4Var2.v;
            try {
                d26.N(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                ezcVar2 = ezcVar3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return nal.a((kv6) ezcVar2.e, th);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[LOOP:0: B:16:0x0050->B:20:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009f -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object b(defpackage.o1g r6, defpackage.qy2 r7, defpackage.kv6 r8, java.lang.Object r9, defpackage.yra r10, defpackage.pp6 r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br4.b(o1g, qy2, kv6, java.lang.Object, yra, pp6, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013f, code lost:
    
        if (r1 == r12) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.kv6 r16, java.lang.Object r17, defpackage.yra r18, defpackage.pp6 r19, defpackage.la3 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br4.c(kv6, java.lang.Object, yra, pp6, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00af -> B:28:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object d(defpackage.qy2 r8, defpackage.kv6 r9, java.lang.Object r10, defpackage.yra r11, defpackage.pp6 r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br4.d(qy2, kv6, java.lang.Object, yra, pp6, la3):java.lang.Object");
    }
}
