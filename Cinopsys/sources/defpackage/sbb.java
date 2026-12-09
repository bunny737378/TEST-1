package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sbb implements Parcelable {
    public static final Parcelable.Creator<sbb> CREATOR = new in3((byte) 5);
    public final String q;
    public final qbh t;
    public boolean u;

    public sbb(Parcel parcel) {
        this.u = false;
        this.q = parcel.readString();
        this.u = parcel.readByte() != 0;
        this.t = (qbh) parcel.readParcelable(qbh.class.getClassLoader());
    }

    public static rbb[] b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        rbb[] rbbVarArr = new rbb[list.size()];
        rbb rbbVarA = ((sbb) list.get(0)).a();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            rbb rbbVarA2 = ((sbb) list.get(i)).a();
            if (z || !((sbb) list.get(i)).u) {
                rbbVarArr[i] = rbbVarA2;
            } else {
                rbbVarArr[0] = rbbVarA2;
                rbbVarArr[i] = rbbVarA;
                z = true;
            }
        }
        if (!z) {
            rbbVarArr[0] = rbbVarA;
        }
        return rbbVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0089  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
    public static sbb c(String str) {
        f43 f43Var;
        rra rraVar;
        rra rraVarB;
        double dDoubleValue;
        boolean z = false;
        z = false;
        sbb sbbVar = new sbb(str.replace("-", ""), new hi2(z ? (byte) 1 : (byte) 0));
        f33 f33VarE = f33.e();
        if (f33VarE.n()) {
            double dRandom = Math.random();
            synchronized (f43.class) {
                f43Var = f43.E;
                if (f43Var == null) {
                    f43Var = new f43((byte) 10);
                    f43.E = f43Var;
                }
            }
            rra rraVarH = f33VarE.h(f43Var);
            if (rraVarH.b()) {
                dDoubleValue = ((Double) rraVarH.a()).doubleValue() / 100.0d;
                if (!f33.o(dDoubleValue)) {
                    rraVar = f33VarE.a.getDouble("fpr_vc_session_sampling_rate");
                    if (rraVar.b() || !f33.o(((Double) rraVar.a()).doubleValue())) {
                        rraVarB = f33VarE.b(f43Var);
                        if (!rraVarB.b() && f33.o(((Double) rraVarB.a()).doubleValue())) {
                            dDoubleValue = ((Double) rraVarB.a()).doubleValue();
                        } else if (f33VarE.a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else {
                        f33VarE.c.d("com.google.firebase.perf.SessionSamplingRate", ((Double) rraVar.a()).doubleValue());
                        dDoubleValue = ((Double) rraVar.a()).doubleValue();
                    }
                }
            } else {
                rraVar = f33VarE.a.getDouble("fpr_vc_session_sampling_rate");
                if (rraVar.b()) {
                    rraVarB = f33VarE.b(f43Var);
                    if (!rraVarB.b()) {
                        if (f33VarE.a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (f33VarE.a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                } else {
                    rraVarB = f33VarE.b(f43Var);
                    if (!rraVarB.b()) {
                        if (f33VarE.a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (f33VarE.a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                }
            }
            if (dRandom < dDoubleValue) {
                z = true;
            }
        }
        sbbVar.u = z;
        return sbbVar;
    }

    public final rbb a() {
        qbb qbbVarU = rbb.u();
        qbbVarU.j();
        ((rbb) qbbVarU.t).v(this.q);
        if (this.u) {
            qbbVarU.j();
            ((rbb) qbbVarU.t).r();
        }
        return (rbb) qbbVarU.h();
    }

    public final boolean d() {
        c43 c43Var;
        long jLongValue;
        long jB = this.t.b() / 60000000;
        f33 f33VarE = f33.e();
        f33VarE.getClass();
        synchronized (c43.class) {
            c43Var = c43.E;
            if (c43Var == null) {
                c43Var = new c43((byte) 10);
                c43.E = c43Var;
            }
        }
        rra rraVarI = f33VarE.i(c43Var);
        if (!rraVarI.b() || ((Long) rraVarI.a()).longValue() <= 0) {
            rra rraVar = f33VarE.a.getLong("fpr_session_max_duration_min");
            if (!rraVar.b() || ((Long) rraVar.a()).longValue() <= 0) {
                rra rraVarC = f33VarE.c(c43Var);
                jLongValue = (!rraVarC.b() || ((Long) rraVarC.a()).longValue() <= 0) ? 240L : ((Long) rraVarC.a()).longValue();
            } else {
                f33VarE.c.e("com.google.firebase.perf.SessionsMaxDurationMinutes", ((Long) rraVar.a()).longValue());
                jLongValue = ((Long) rraVar.a()).longValue();
            }
        } else {
            jLongValue = ((Long) rraVarI.a()).longValue();
        }
        return jB > jLongValue;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.q);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.t, 0);
    }

    public sbb(String str, hi2 hi2Var) {
        this.u = false;
        this.q = str;
        this.t = new qbh();
    }
}
