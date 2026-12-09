package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class f3j extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ g3j B;
    public int w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3j(g3j g3jVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = g3jVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((f3j) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new f3j(this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x010a A[Catch: Exception -> 0x0141, CancellationException -> 0x0152, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0152, Exception -> 0x0141, blocks: (B:10:0x0029, B:40:0x00f5, B:43:0x010a, B:16:0x0040, B:36:0x00d1, B:19:0x004c, B:33:0x00ae, B:22:0x0055, B:30:0x008e, B:23:0x005b, B:28:0x0075, B:26:0x0064), top: B:50:0x0015 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x010a, please report this as an issue */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        int iIntValue;
        Object objM1;
        int iIntValue2;
        Object objM2;
        int i;
        int i2;
        int iIntValue3;
        Object objM3;
        int i3;
        int i4;
        int i5;
        int iIntValue4;
        Object objM4;
        int i6;
        int i7;
        int i8;
        int iIntValue5;
        e3j e3jVar;
        g3j g3jVar = this.B;
        ef8 ef8Var = g3jVar.c;
        w1j w1jVar = g3jVar.a;
        byte b = this.A;
        int i9 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                this.A = (byte) 1;
                objM0 = leg.M0(this, new tse(i9, ja3Var, (byte) 26), w1jVar.a, true, false);
                if (objM0 != jc3Var) {
                }
                return jc3Var;
            }
            if (b == 1) {
                d26.N(obj);
                objM0 = obj;
            } else {
                if (b == 2) {
                    iIntValue = this.w;
                    d26.N(obj);
                    objM1 = obj;
                    iIntValue2 = ((Number) objM1).intValue();
                    this.w = iIntValue;
                    this.x = iIntValue2;
                    this.A = (byte) 3;
                    objM2 = leg.M0(this, new tse(i9, ja3Var, (byte) 27), w1jVar.a, true, false);
                    if (objM2 != jc3Var) {
                        i = iIntValue;
                        i2 = iIntValue2;
                        iIntValue3 = ((Number) objM2).intValue();
                        this.w = i;
                        this.x = i2;
                        this.y = iIntValue3;
                        this.A = (byte) 4;
                        objM3 = leg.M0(this, new tse(i9, ja3Var, (byte) 25), w1jVar.a, true, false);
                        if (objM3 != jc3Var) {
                            int i10 = i;
                            i3 = i2;
                            i4 = iIntValue3;
                            i5 = i10;
                            iIntValue4 = ((Number) objM3).intValue();
                            this.w = i5;
                            this.x = i3;
                            this.y = i4;
                            this.z = iIntValue4;
                            this.A = (byte) 5;
                            objM4 = leg.M0(this, new tse(i9, ja3Var, (byte) 24), w1jVar.a, true, false);
                            if (objM4 != jc3Var) {
                                i6 = iIntValue4;
                                i7 = i5;
                            }
                        }
                    }
                    return jc3Var;
                }
                if (b == 3) {
                    i2 = this.x;
                    int i11 = this.w;
                    d26.N(obj);
                    i = i11;
                    objM2 = obj;
                    iIntValue3 = ((Number) objM2).intValue();
                    this.w = i;
                    this.x = i2;
                    this.y = iIntValue3;
                    this.A = (byte) 4;
                    objM3 = leg.M0(this, new tse(i9, ja3Var, (byte) 25), w1jVar.a, true, false);
                    if (objM3 != jc3Var) {
                        int i12 = i;
                        i3 = i2;
                        i4 = iIntValue3;
                        i5 = i12;
                        iIntValue4 = ((Number) objM3).intValue();
                        this.w = i5;
                        this.x = i3;
                        this.y = i4;
                        this.z = iIntValue4;
                        this.A = (byte) 5;
                        objM4 = leg.M0(this, new tse(i9, ja3Var, (byte) 24), w1jVar.a, true, false);
                        if (objM4 != jc3Var) {
                            i6 = iIntValue4;
                            i7 = i5;
                        }
                    }
                    return jc3Var;
                }
                if (b == 4) {
                    i4 = this.y;
                    int i13 = this.x;
                    i5 = this.w;
                    d26.N(obj);
                    i3 = i13;
                    objM3 = obj;
                    iIntValue4 = ((Number) objM3).intValue();
                    this.w = i5;
                    this.x = i3;
                    this.y = i4;
                    this.z = iIntValue4;
                    this.A = (byte) 5;
                    objM4 = leg.M0(this, new tse(i9, ja3Var, (byte) 24), w1jVar.a, true, false);
                    if (objM4 != jc3Var) {
                        i6 = iIntValue4;
                        i7 = i5;
                    }
                    return jc3Var;
                }
                if (b != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i14 = this.z;
                i4 = this.y;
                int i15 = this.x;
                int i16 = this.w;
                d26.N(obj);
                i7 = i16;
                i6 = i14;
                i3 = i15;
                objM4 = obj;
            }
            i8 = i4;
            iIntValue5 = ((Number) objM4).intValue();
            e3jVar = new e3j(i7, i3, i8, i6, iIntValue5);
            if (i7 + i3 + i8 + i6 + iIntValue5 == 0) {
                return e3jVar;
            }
            leg.X0(ef8Var.a, null, "Watch state diverges from the ledger: " + i7 + " episodes watched with no play, " + i3 + " plays on unwatched episodes, " + i8 + " movies watched with no play, " + i6 + " shows with a stale episode count, " + iIntValue5 + " plays the backend will never receive", false);
            return e3jVar;
            iIntValue = ((Number) objM0).intValue();
            this.w = iIntValue;
            this.A = (byte) 2;
            objM1 = leg.M0(this, new tse(i9, ja3Var, (byte) 23), w1jVar.a, true, false);
            if (objM1 != jc3Var) {
                iIntValue2 = ((Number) objM1).intValue();
                this.w = iIntValue;
                this.x = iIntValue2;
                this.A = (byte) 3;
                objM2 = leg.M0(this, new tse(i9, ja3Var, (byte) 27), w1jVar.a, true, false);
                if (objM2 != jc3Var) {
                    i = iIntValue;
                    i2 = iIntValue2;
                    iIntValue3 = ((Number) objM2).intValue();
                    this.w = i;
                    this.x = i2;
                    this.y = iIntValue3;
                    this.A = (byte) 4;
                    objM3 = leg.M0(this, new tse(i9, ja3Var, (byte) 25), w1jVar.a, true, false);
                    if (objM3 != jc3Var) {
                        int i17 = i;
                        i3 = i2;
                        i4 = iIntValue3;
                        i5 = i17;
                        iIntValue4 = ((Number) objM3).intValue();
                        this.w = i5;
                        this.x = i3;
                        this.y = i4;
                        this.z = iIntValue4;
                        this.A = (byte) 5;
                        objM4 = leg.M0(this, new tse(i9, ja3Var, (byte) 24), w1jVar.a, true, false);
                        if (objM4 != jc3Var) {
                            i6 = iIntValue4;
                            i7 = i5;
                            i8 = i4;
                            iIntValue5 = ((Number) objM4).intValue();
                            e3jVar = new e3j(i7, i3, i8, i6, iIntValue5);
                            if (i7 + i3 + i8 + i6 + iIntValue5 == 0) {
                                return e3jVar;
                            }
                            leg.X0(ef8Var.a, null, "Watch state diverges from the ledger: " + i7 + " episodes watched with no play, " + i3 + " plays on unwatched episodes, " + i8 + " movies watched with no play, " + i6 + " shows with a stale episode count, " + iIntValue5 + " plays the backend will never receive", false);
                            return e3jVar;
                        }
                    }
                }
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(ef8Var.a, null, bjb.p("Watch state audit failed (non-fatal): ", e2.getMessage()), false);
            return null;
        }
    }
}
