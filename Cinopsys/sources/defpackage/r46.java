package defpackage;

import android.os.Parcel;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r46[], still in use, count: 1, list:
  (r0v1 r46[]) from 0x003c: CONSTRUCTOR (r0v1 r46[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:61) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class r46 implements l9d {
    WITHOUT_PRORATION("WITHOUT_PRORATION"),
    WITH_TIME_PRORATION("WITH_TIME_PRORATION"),
    CHARGE_FULL_PRICE("CHARGE_FULL_PRICE"),
    CHARGE_PRORATED_PRICE("CHARGE_PRORATED_PRICE"),
    DEFERRED("DEFERRED");

    private static final /* synthetic */ vs4 $ENTRIES;
    public static final q46 CREATOR = new q46();
    private final int playBillingClientMode;

    static {
        $ENTRIES = new ws4(new r46[]{r0, r1, r3, r4, r2});
    }

    public r46(String str) {
        super(str, i);
        this.playBillingClientMode = i;
    }

    public static r46 valueOf(String str) {
        return (r46) Enum.valueOf(r46.class, str);
    }

    public static r46[] values() {
        return (r46[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
