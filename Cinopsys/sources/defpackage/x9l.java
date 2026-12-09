package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class x9l extends qtk {
    public final jyg f;

    public x9l(jyg jygVar) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.f = jygVar;
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        jyg jygVar = this.f;
        switch (i) {
            case 1:
                Status status = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status, null, jygVar);
                return true;
            case 2:
                Status status2 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status2, null, jygVar);
                return true;
            case 3:
                Status status3 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status3, null, jygVar);
                return true;
            case 4:
                Status status4 = (Status) stk.a(parcel, Status.CREATOR);
                w8l w8lVar = (w8l) stk.a(parcel, w8l.CREATOR);
                stk.d(parcel);
                ayc.n0(status4, w8lVar, jygVar);
                return true;
            case 5:
                Status status5 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status5, null, jygVar);
                return true;
            case 6:
                Status status6 = (Status) stk.a(parcel, Status.CREATOR);
                e9l e9lVar = (e9l) stk.a(parcel, e9l.CREATOR);
                stk.d(parcel);
                ayc.n0(status6, e9lVar, jygVar);
                return true;
            case 7:
                Status status7 = (Status) stk.a(parcel, Status.CREATOR);
                b9l b9lVar = (b9l) stk.a(parcel, b9l.CREATOR);
                stk.d(parcel);
                ayc.n0(status7, b9lVar, jygVar);
                return true;
            case 8:
                Status status8 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status8, null, jygVar);
                return true;
            case 9:
                Status status9 = (Status) stk.a(parcel, Status.CREATOR);
                g9l g9lVar = (g9l) stk.a(parcel, g9l.CREATOR);
                stk.d(parcel);
                ayc.n0(status9, g9lVar, jygVar);
                return true;
            case 10:
                Status status10 = (Status) stk.a(parcel, Status.CREATOR);
                w8l w8lVar2 = (w8l) stk.a(parcel, w8l.CREATOR);
                stk.d(parcel);
                ayc.n0(status10, w8lVar2, jygVar);
                return true;
            case 11:
                Status status11 = (Status) stk.a(parcel, Status.CREATOR);
                parcel.readLong();
                stk.d(parcel);
                ayc.n0(status11, null, jygVar);
                return true;
            case 12:
                Status status12 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status12, null, jygVar);
                return true;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Status status13 = (Status) stk.a(parcel, Status.CREATOR);
                l9l l9lVar = (l9l) stk.a(parcel, l9l.CREATOR);
                stk.d(parcel);
                ayc.n0(status13, l9lVar, jygVar);
                return true;
            case 14:
                Status status14 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status14, null, jygVar);
                return true;
            case 15:
                Status status15 = (Status) stk.a(parcel, Status.CREATOR);
                stk.d(parcel);
                ayc.n0(status15, null, jygVar);
                return true;
            case 16:
                Status status16 = (Status) stk.a(parcel, Status.CREATOR);
                long j = parcel.readLong();
                stk.d(parcel);
                ayc.n0(status16, Long.valueOf(j), jygVar);
                return true;
            default:
                return false;
        }
    }
}
