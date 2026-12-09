package defpackage;

import android.text.format.DateFormat;
import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class fi8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ MainActivity y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fi8(MainActivity mainActivity, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mainActivity;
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
        return ((fi8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.y;
        switch (b) {
            case 0:
                return new fi8(mainActivity, ja3Var, (byte) 0);
            default:
                return new fi8(mainActivity, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        MainActivity mainActivity = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    ba1 ba1Var = mainActivity.v().b;
                    this.x = (byte) 1;
                    obj = bf3.v(ba1Var, this);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((Boolean) obj).booleanValue()) {
                    return woiVar;
                }
                zsg zsgVar = mainActivity.h0;
                if (zsgVar == null) {
                    e77.X("syncPreferencesManager");
                    throw null;
                }
                boolean zIs24HourFormat = DateFormat.is24HourFormat(mainActivity);
                this.x = (byte) 2;
                if (zsgVar.R(zIs24HourFormat, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    this.x = (byte) 1;
                    if (bf3.p(3000L, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ny6 ny6VarU = mainActivity.u();
                this.x = (byte) 2;
                if (ny6VarU.b(this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }
}
