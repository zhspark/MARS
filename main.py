import argparse
import os
import subprocess
import sys
import time

SCRIPTS_TO_RUN = [
    "src/module1/creatfile.py",
    "src/module2/scalabrino_scoresmodel.py",
    "src/module2/LLM_scoresmodel.py",
    "src/module2/failure_rates_LLM.py",
    "src/module2/failure_rates_scalabrino.py",
    "src/modeule3/scalabrino_RQ2.py",
    "src/modeule3/LLM_RQ2.py",
    "src/diff_localization/RQ4.py",
]


def main():
    parser = argparse.ArgumentParser(description="Run the MARS experiment pipeline.")
    parser.add_argument("--dataset", type=int, choices=(1, 2), default=1,
                        help="Dataset to use (1 or 2; default: 1).")
    args = parser.parse_args()
    env = os.environ.copy()
    env["MARS_DATASET"] = str(args.dataset)

    print(f"Starting automated experiment pipeline (dataset {args.dataset})\n")
    total_start_time = time.time()
    for i, script in enumerate(SCRIPTS_TO_RUN, start=1):
        print(f"[{i}/{len(SCRIPTS_TO_RUN)}] Running: {script}")
        if not os.path.exists(script):
            print(f"Error: Script file not found: {script}")
            sys.exit(1)
        start_time = time.time()
        try:
            subprocess.run([sys.executable, script], check=True, env=env)
            print(f"Success: {script} (Elapsed: {time.time() - start_time:.1f} seconds)\n")
        except subprocess.CalledProcessError as e:
            print(f"Error: Script {script} exited with an error (Return code: {e.returncode}).")
            print("Pipeline stopped automatically. Please fix the script and run again.")
            sys.exit(1)
        except KeyboardInterrupt:
            print("\nManual interruption detected (Ctrl+C). Pipeline stopped.")
            sys.exit(0)
    total_elapsed = time.time() - total_start_time
    print(f"All tasks completed. Total elapsed time: {total_elapsed/60:.2f} minutes ({total_elapsed:.1f} seconds)")


if __name__ == "__main__":
    main()
