package j$.time.temporal;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public enum ChronoUnit implements TemporalUnit {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");

    public final String a;

    static {
        j$.time.d.H(1L);
        j$.time.d.H(1000L);
        j$.time.d.H(1000000L);
        j$.time.d.B(1L, 0);
        j$.time.d.B(60L, 0);
        j$.time.d.B(3600L, 0);
        j$.time.d.B(43200L, 0);
        j$.time.d.B(86400L, 0);
        j$.time.d.B(604800L, 0);
        j$.time.d.B(2629746L, 0);
        j$.time.d.B(31556952L, 0);
        j$.time.d.B(315569520L, 0);
        j$.time.d.B(3155695200L, 0);
        j$.time.d.B(31556952000L, 0);
        j$.time.d.B(31556952000000000L, 0);
        j$.time.d.B(Long.MAX_VALUE, 999999999);
    }

    ChronoUnit(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final Temporal B(Temporal temporal, long j) {
        return temporal.b(j, this);
    }

    @Override // j$.time.temporal.TemporalUnit
    public final long s(Temporal temporal, Temporal temporal2) {
        return temporal.until(temporal2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
