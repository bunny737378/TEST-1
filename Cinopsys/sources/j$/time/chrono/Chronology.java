package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public interface Chronology extends Comparable<Chronology> {
    static Chronology ofLocale(Locale locale) {
        return a.ofLocale(locale);
    }

    static Chronology r(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        Chronology chronology = (Chronology) temporalAccessor.e(j$.time.temporal.n.b);
        p pVar = p.d;
        if (chronology != null) {
            return chronology;
        }
        Objects.requireNonNull(pVar, "defaultObj");
        return pVar;
    }

    List A();

    j C(int i);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    int compareTo(Chronology chronology);

    int E(j jVar, int i);

    ChronoLocalDate I(TemporalAccessor temporalAccessor);

    ChronoLocalDate L();

    default ChronoLocalDateTime M(TemporalAccessor temporalAccessor) {
        try {
            return I(temporalAccessor).K(LocalTime.B(temporalAccessor));
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e);
        }
    }

    ChronoLocalDate P(int i, int i2, int i3);

    ChronoLocalDate R(Map map, j$.time.format.c0 c0Var);

    default ChronoZonedDateTime S(Instant instant, ZoneId zoneId) {
        return i.H(this, instant, zoneId);
    }

    boolean V(long j);

    boolean equals(Object obj);

    String getId();

    int hashCode();

    ChronoLocalDate q(long j);

    String toString();

    String u();

    default ChronoZonedDateTime v(TemporalAccessor temporalAccessor) {
        try {
            ZoneId zoneIdS = ZoneId.s(temporalAccessor);
            try {
                return S(Instant.B(temporalAccessor), zoneIdS);
            } catch (DateTimeException unused) {
                return i.B(zoneIdS, null, e.s(this, M(temporalAccessor)));
            }
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e);
        }
    }

    ChronoLocalDate w(int i, int i2);

    j$.time.temporal.p z(ChronoField chronoField);
}
