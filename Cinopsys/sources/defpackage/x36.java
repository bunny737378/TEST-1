package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class x36 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ c46 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x36(c46 c46Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = c46Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((x36) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        c46 c46Var = this.y;
        switch (b) {
            case 0:
                return new x36(c46Var, ja3Var, (byte) 0);
            default:
                return new x36(c46Var, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: Exception -> 0x00c7, CancellationException -> 0x00e8, TRY_ENTER, TryCatch #2 {CancellationException -> 0x00e8, Exception -> 0x00c7, blocks: (B:10:0x001f, B:32:0x00b7, B:13:0x002a, B:27:0x008c, B:29:0x0090, B:30:0x00a0, B:25:0x006c), top: B:58:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0090 A[Catch: Exception -> 0x00c7, CancellationException -> 0x00e8, TryCatch #2 {CancellationException -> 0x00e8, Exception -> 0x00c7, blocks: (B:10:0x001f, B:32:0x00b7, B:13:0x002a, B:27:0x008c, B:29:0x0090, B:30:0x00a0, B:25:0x006c), top: B:58:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[Catch: Exception -> 0x00c7, CancellationException -> 0x00e8, TryCatch #2 {CancellationException -> 0x00e8, Exception -> 0x00c7, blocks: (B:10:0x001f, B:32:0x00b7, B:13:0x002a, B:27:0x008c, B:29:0x0090, B:30:0x00a0, B:25:0x006c), top: B:58:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        byte[] bArr;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        c46 c46Var = this.y;
        woi woiVar = woi.a;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                ef8 ef8Var = SyncWorker.i;
                ba0 ba0VarD = uug.d(c46Var.b);
                this.x = (byte) 1;
                obj = bf3.v(ba0VarD, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                if (((Boolean) obj).booleanValue()) {
                    c46.n.getClass();
                    n5g n5gVar = c46Var.i;
                    n5gVar.getClass();
                    n5gVar.n(null, xi4.a);
                } else {
                    this.x = (byte) 2;
                    if (c46Var.r(this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            default:
                byte b4 = this.x;
                try {
                    if (b4 != 0) {
                        if (b4 == 1) {
                            d26.N(obj);
                        } else {
                            if (b4 == 2) {
                                d26.N(obj);
                                str = (String) obj;
                                if (str == null) {
                                    n5g n5gVar2 = c46Var.i;
                                    zi4 zi4Var = new zi4("Not signed in", false, true);
                                    n5gVar2.getClass();
                                    n5gVar2.n(null, zi4Var);
                                } else {
                                    n5g n5gVar3 = c46Var.i;
                                    cj4 cj4Var = new cj4("Downloading from Google Drive...");
                                    n5gVar3.getClass();
                                    n5gVar3.n(null, cj4Var);
                                    ay3 ay3Var = xc4.a;
                                    gx3 gx3Var = gx3.u;
                                    o36 o36Var = new o36(c46Var, str, ja3Var, b2);
                                    this.x = (byte) 3;
                                    obj = i53.T(gx3Var, o36Var, this);
                                    if (obj == jc3Var) {
                                        return jc3Var;
                                    }
                                    bArr = (byte[]) obj;
                                    if (bArr == null) {
                                        n5g n5gVar4 = c46Var.i;
                                        zi4 zi4Var2 = new zi4("No legacy backup found", false, true);
                                        n5gVar4.getClass();
                                        n5gVar4.n(null, zi4Var2);
                                    } else {
                                        n5g n5gVar5 = c46Var.i;
                                        cj4 cj4Var2 = new cj4("Restoring data...");
                                        n5gVar5.getClass();
                                        n5gVar5.n(null, cj4Var2);
                                        this.x = (byte) 4;
                                        if (c46Var.v(bArr, false, this) == jc3Var) {
                                            return jc3Var;
                                        }
                                    }
                                }
                                return woiVar;
                            }
                            if (b4 == 3) {
                                d26.N(obj);
                                bArr = (byte[]) obj;
                                if (bArr == null) {
                                    n5g n5gVar6 = c46Var.i;
                                    zi4 zi4Var3 = new zi4("No legacy backup found", false, true);
                                    n5gVar6.getClass();
                                    n5gVar6.n(null, zi4Var3);
                                } else {
                                    n5g n5gVar7 = c46Var.i;
                                    cj4 cj4Var3 = new cj4("Restoring data...");
                                    n5gVar7.getClass();
                                    n5gVar7.n(null, cj4Var3);
                                    this.x = (byte) 4;
                                    if (c46Var.v(bArr, false, this) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                return woiVar;
                            }
                            if (b4 != 4) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                        }
                        n5g n5gVar8 = c46Var.i;
                        bj4 bj4Var = bj4.a;
                        n5gVar8.getClass();
                        n5gVar8.n(null, bj4Var);
                        c46.n.getClass();
                        return woiVar;
                    }
                    d26.N(obj);
                    n5g n5gVar9 = c46Var.i;
                    cj4 cj4Var4 = new cj4();
                    n5gVar9.getClass();
                    n5gVar9.n(null, cj4Var4);
                    this.x = (byte) 1;
                    if (c46Var.b(this) == jc3Var) {
                        return jc3Var;
                    }
                    this.x = (byte) 2;
                    obj = c46Var.k(this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                    str = (String) obj;
                    if (str == null) {
                        n5g n5gVar10 = c46Var.i;
                        zi4 zi4Var4 = new zi4("Not signed in", false, true);
                        n5gVar10.getClass();
                        n5gVar10.n(null, zi4Var4);
                    } else {
                        n5g n5gVar11 = c46Var.i;
                        cj4 cj4Var5 = new cj4("Downloading from Google Drive...");
                        n5gVar11.getClass();
                        n5gVar11.n(null, cj4Var5);
                        ay3 ay3Var2 = xc4.a;
                        gx3 gx3Var2 = gx3.u;
                        o36 o36Var2 = new o36(c46Var, str, ja3Var, b2);
                        this.x = (byte) 3;
                        obj = i53.T(gx3Var2, o36Var2, this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        bArr = (byte[]) obj;
                        if (bArr == null) {
                            n5g n5gVar12 = c46Var.i;
                            zi4 zi4Var5 = new zi4("No legacy backup found", false, true);
                            n5gVar12.getClass();
                            n5gVar12.n(null, zi4Var5);
                        } else {
                            n5g n5gVar13 = c46Var.i;
                            cj4 cj4Var6 = new cj4("Restoring data...");
                            n5gVar13.getClass();
                            n5gVar13.n(null, cj4Var6);
                            this.x = (byte) 4;
                            if (c46Var.v(bArr, false, this) == jc3Var) {
                                return jc3Var;
                            }
                            n5g n5gVar14 = c46Var.i;
                            bj4 bj4Var2 = bj4.a;
                            n5gVar14.getClass();
                            n5gVar14.n(null, bj4Var2);
                            c46.n.getClass();
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(c46.n.a, "Legacy restore failed", e2);
                    n5g n5gVar15 = c46Var.i;
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "Restore failed";
                    }
                    zi4 zi4Var6 = new zi4(message, false, true);
                    n5gVar15.getClass();
                    n5gVar15.n(null, zi4Var6);
                }
                return woiVar;
        }
    }
}
