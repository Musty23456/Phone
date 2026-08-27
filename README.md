# Phone Lookup (Android)

Wani ƙaramin Android app da aka rubuta da **Kotlin**, mai amfani da laburaren
[libphonenumber](https://github.com/google/libphonenumber) don bincika bayanan
jama'a (public metadata) game da lambar waya:

- Ƙasa / yanki (country / region)
- Gari mai alaƙa da lambar (offline geocoding)
- Kamfanin waya / carrier (idan ana da bayanin a cikin database)
- Nau'in lamba: Mobile, Landline, VoIP, Toll-free, da sauransu
- Maɓalli don bincika lambar a Google (buɗe browser)

## Yadda ake gudanarwa

1. Buɗe fayil ɗin nan a **Android Studio** (File → Open → zaɓi wannan
   folder).
2. Bari Android Studio ya sync Gradle (zai sauke wrapper da dependencies
   ta atomatik idan kana da intanet).
3. Danna **Run** don gina app ɗin akan emulator ko na'urar Android.

## Muhimmin bayani game da amfani

Wannan app yana amfani da **bayanan jama'a kawai** (public metadata daga
lambar waya kanta — ba account na sirri ba). Ba ya:

- Bin diddigin wurin (GPS location) na wanda ke da lambar
- Karanta saƙonni, kiran waya, ko wani bayani na sirri
- Yin scraping na asusun social media ba tare da izini ba

Idan kana son ƙara fasali irin su "duba ko lamba tana da account akan
WhatsApp/Telegram", ka lura cewa yawancin irin waɗannan dole ne su bi
ka'idojin API na hukuma kuma su sami izinin mai lambar — in ba haka ba
zai iya zama keta sirri (stalking) kuma haramun ne a mafi yawan ƙasashe.

## Fasaha da aka yi amfani da su

- Kotlin
- Android View Binding
- [libphonenumber-android](https://github.com/MichaelRocks/libphonenumber-android)
