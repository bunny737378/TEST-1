package j$.time.temporal;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements k {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ l(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // j$.time.temporal.k
    public final Temporal f(Temporal temporal) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                int iH = temporal.h(ChronoField.DAY_OF_WEEK);
                if (iH == i) {
                    return temporal;
                }
                int i2 = iH - i;
                return temporal.b(i2 >= 0 ? 7 - i2 : -i2, ChronoUnit.DAYS);
            default:
                int iH2 = temporal.h(ChronoField.DAY_OF_WEEK);
                if (iH2 == i) {
                    return temporal;
                }
                int i3 = i - iH2;
                return temporal.d(i3 >= 0 ? 7 - i3 : -i3, ChronoUnit.DAYS);
        }
    }
}
