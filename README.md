# Moj IT Servis

A demo Android app for booking computer devices in for repair. The user picks a device, enters their contact details, describes the problem, chooses a date and time for the visit, and confirms the booking.

> Built for the **Mobile Application Development (Assignment 8)** course, adapted from the *Android Developer Fundamentals* material. The app is a demo: no data is sent to a server.

## Screenshots

| Device selection | Booking form | Date picker | Time picker | Confirmation |
|:---:|:---:|:---:|:---:|:---:|
| <img src="screenshots/main.png" width="180"> | <img src="screenshots/rezervacija.png" width="180"> | <img src="screenshots/datepicker.png" width="180"> | <img src="screenshots/timepicker.png" width="180"> | <img src="screenshots/dialog.png" width="180"> |

## Features

- **Start screen** with three devices (Computer, Phone, Printer), each with an image, a short description and a `contentDescription`
- **Explicit Intent** opens `RezervacijaActivity`; the selected device is passed with `putExtra` and shown in the title
- **Scrollable form** (`ScrollView`) with fields for name, email, phone and problem description, each with a matching keyboard (`inputType`)
- **Spinner** for the service type (Diagnostics, Repair, Upgrade, Other), filled from a `string-array` through an `ArrayAdapter`
- **DatePickerDialog** and **TimePickerDialog** for choosing the appointment; past dates can't be selected
- **RadioGroup** for the contact method (Email, Phone call, SMS), with a `Toast` on every change
- **Input validation**: required fields, valid email address, selected date, time and contact method (`setError` / `Toast`)
- **AlertDialog** with a booking summary and CONFIRM / CANCEL buttons
- All UI text lives in `strings.xml`; the Back button and the toolbar Up arrow both work

> The app's interface is in Slovenian.

## Tech stack

| | |
|---|---|
| Language | Java 11 |
| UI | XML layouts, Material Components |
| Min SDK | 26 (Android 8.0) |
| Target SDK | 37 |
| Tools | Android Studio, Gradle (Kotlin DSL) |

## Project structure

```
app/src/main/
├── java/com/patrik/mojitservis/
│   ├── MainActivity.java          # device selection, starts the Intent
│   └── RezervacijaActivity.java   # form, pickers, validation, dialog
├── res/layout/
│   ├── activity_main.xml
│   └── activity_rezervacija.xml
├── res/values/strings.xml         # all UI text and the Spinner string-array
└── AndroidManifest.xml
```

## Getting started

1. Clone the repository:
   ```bash
   git clone https://github.com/patrik641/MojItServis.git
   ```
2. Open the folder in **Android Studio** and wait for Gradle to sync.
3. Run the app on an emulator or a physical device (Android 8.0 or newer).

## Testing

| Test | Expected result |
|---|---|
| Tap each of the three images | The form opens with the matching device in the title |
| Enter email, phone and description | The appropriate keyboards appear |
| Change the Spinner and RadioGroup | The selected service and only one contact method are saved |
| Pick a date and time | Both pickers open and the values appear in the form |
| Leave a required field empty | A warning appears and the confirmation dialog doesn't open |
| CONFIRM / CANCEL in the dialog | CONFIRM shows a Toast, CANCEL keeps the form |

## Author

**Patrik Beltram**
