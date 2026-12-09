package defpackage;

import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes.dex */
public final class ac2 extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ CinopsysApp B;
    public n61 w;
    public i41 x;
    public boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(CinopsysApp cinopsysApp, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = cinopsysApp;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ac2) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ac2(this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008f A[PHI: r1 r5 r6 r7
      0x008f: PHI (r1v7 boolean) = (r1v6 boolean), (r1v10 boolean) binds: [B:24:0x008d, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r5v2 java.lang.Object) = (r5v1 java.lang.Object), (r5v8 java.lang.Object) binds: [B:24:0x008d, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r6v4 i41) = (r6v3 i41), (r6v8 i41) binds: [B:24:0x008d, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r7v7 n61) = (r7v6 n61), (r7v12 n61) binds: [B:24:0x008d, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        n61 n61Var;
        Object objV;
        Object objV2;
        n61 n61Var2;
        boolean z;
        i41 i41Var;
        Object objV3;
        long jLongValue;
        Object objV4;
        i41 i41Var2;
        long j;
        hi4 hi4Var;
        byte b = this.A;
        CinopsysApp cinopsysApp = this.B;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            zj7 zj7Var = cinopsysApp.y;
            if (zj7Var == null) {
                e77.X("backupPreferencesManager");
                throw null;
            }
            n61Var = (n61) zj7Var.getValue();
            nj njVar = n61Var.c;
            this.w = n61Var;
            this.A = (byte) 1;
            objV = bf3.v(njVar, this);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            n61Var = this.w;
            d26.N(obj);
            objV = obj;
        } else {
            if (b == 2) {
                z = this.y;
                n61 n61Var3 = this.w;
                d26.N(obj);
                n61Var2 = n61Var3;
                objV2 = obj;
                i41Var = (i41) objV2;
                ef8 ef8Var = DriveBackupWorker.j;
                ae0.o(cinopsysApp, i41Var, x05.q);
                nj njVar2 = n61Var2.e;
                this.w = n61Var2;
                this.x = i41Var;
                this.y = z;
                this.A = (byte) 3;
                objV3 = bf3.v(njVar2, this);
                if (objV3 != jc3Var) {
                    jLongValue = ((Number) objV3).longValue();
                    nj njVar3 = n61Var2.o;
                    this.w = null;
                    this.x = i41Var;
                    this.y = z;
                    this.z = jLongValue;
                    this.A = (byte) 4;
                    objV4 = bf3.v(njVar3, this);
                    if (objV4 != jc3Var) {
                        i41Var2 = i41Var;
                        j = jLongValue;
                    }
                }
                return jc3Var;
            }
            if (b == 3) {
                z = this.y;
                i41 i41Var3 = this.x;
                n61 n61Var4 = this.w;
                d26.N(obj);
                n61Var2 = n61Var4;
                i41Var = i41Var3;
                objV3 = obj;
                jLongValue = ((Number) objV3).longValue();
                nj njVar4 = n61Var2.o;
                this.w = null;
                this.x = i41Var;
                this.y = z;
                this.z = jLongValue;
                this.A = (byte) 4;
                objV4 = bf3.v(njVar4, this);
                if (objV4 != jc3Var) {
                    i41Var2 = i41Var;
                    j = jLongValue;
                }
                return jc3Var;
            }
            if (b != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.z;
            i41 i41Var4 = this.x;
            d26.N(obj);
            i41Var2 = i41Var4;
            objV4 = obj;
        }
        hi4Var = (hi4) objV4;
        gu3 gu3Var = gu3.a;
        if (cz1.q0(j, hi4Var, gu3.A(), i41Var2)) {
            ef8 ef8Var2 = DriveBackupWorker.j;
            ae0.p(4, cinopsysApp, null);
        }
        return woi.a;
        boolean zBooleanValue = ((Boolean) objV).booleanValue();
        if (zBooleanValue) {
            nj njVar5 = n61Var.d;
            this.w = n61Var;
            this.y = zBooleanValue;
            this.A = (byte) 2;
            objV2 = bf3.v(njVar5, this);
            if (objV2 != jc3Var) {
                n61Var2 = n61Var;
                z = zBooleanValue;
                i41Var = (i41) objV2;
                ef8 ef8Var3 = DriveBackupWorker.j;
                ae0.o(cinopsysApp, i41Var, x05.q);
                nj njVar6 = n61Var2.e;
                this.w = n61Var2;
                this.x = i41Var;
                this.y = z;
                this.A = (byte) 3;
                objV3 = bf3.v(njVar6, this);
                if (objV3 != jc3Var) {
                    jLongValue = ((Number) objV3).longValue();
                    nj njVar7 = n61Var2.o;
                    this.w = null;
                    this.x = i41Var;
                    this.y = z;
                    this.z = jLongValue;
                    this.A = (byte) 4;
                    objV4 = bf3.v(njVar7, this);
                    if (objV4 != jc3Var) {
                        i41Var2 = i41Var;
                        j = jLongValue;
                        hi4Var = (hi4) objV4;
                        gu3 gu3Var2 = gu3.a;
                        if (cz1.q0(j, hi4Var, gu3.A(), i41Var2)) {
                            ef8 ef8Var4 = DriveBackupWorker.j;
                            ae0.p(4, cinopsysApp, null);
                        }
                    }
                }
            }
            return jc3Var;
        }
        return woi.a;
    }
}
